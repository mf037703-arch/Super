package com.example.ui.screens

import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Matrix
import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.net.Uri
import android.provider.Settings
import android.view.Surface
import android.view.TextureView
import android.widget.Toast
import java.util.UUID
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private const val ACCESS_KEY = "FaizanBoss"
private const val TELEGRAM_KEY_URL = "https://t.me/+TDPlW2TkctNmNDA1"
private const val PREFS_LICENSE = "phonepayy_license"
private const val PREF_DEVICE_ID = "device_id"
private const val PREF_BOUND_KEY = "bound_license_key"
private const val PREF_BOUND_DEVICE = "bound_device_id"
private const val PREF_SAVED_KEY = "last_saved_license_key"

private val ALLOWED_LICENSE_KEYS = setOf(
    ACCESS_KEY,
    "KEY_11H3AGPYWR",
    "KEY_8NUW30U8OR",
    "KEY_GWQKACUI5O",
    "KEY_IAFK54O3Z4",
    "KEY_QG0BSEE7Y6",
    "KEY_RVO2J99222",
    "KEY_S2ILKGUPOD",
    "KEY_WZEI1WIUPD",
    "KEY_X0RH8RXLUJ",
)

private fun getOrCreateDeviceId(context: Context): String {
    val prefs = context.getSharedPreferences(PREFS_LICENSE, Context.MODE_PRIVATE)
    val androidId = try {
        Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
    } catch (_: Exception) {
        null
    }
    if (!androidId.isNullOrBlank() && androidId != "9774d56d682e549c") {
        return androidId
    }
    val cached = prefs.getString(PREF_DEVICE_ID, null)
    if (!cached.isNullOrBlank()) return cached
    val generated = "DEV-${UUID.randomUUID().toString().take(12).uppercase()}"
    prefs.edit().putString(PREF_DEVICE_ID, generated).apply()
    return generated
}

@Composable
fun LoginGateScreen(
    onLoginSuccess: () -> Unit,
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val scope = rememberCoroutineScope()

    val licensePrefs = remember { context.getSharedPreferences(PREFS_LICENSE, Context.MODE_PRIVATE) }
    val currentDeviceId = remember { getOrCreateDeviceId(context) }
    val existingBoundKey = remember { licensePrefs.getString(PREF_BOUND_KEY, null) }
    val existingBoundDevice = remember { licensePrefs.getString(PREF_BOUND_DEVICE, null) }
    val savedKey = remember { licensePrefs.getString(PREF_SAVED_KEY, null) }

    var keyInput by remember { mutableStateOf(savedKey ?: existingBoundKey ?: "") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isMuted by remember { mutableStateOf(false) }
    val shakeOffset = remember { Animatable(0f) }

    val triggerFail: (String) -> Unit = { message ->
        errorMessage = message
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        scope.launch {
            val offsets = listOf(18f, -18f, 14f, -14f, 8f, -8f, 0f)
            offsets.forEach { target ->
                shakeOffset.animateTo(target, tween(45))
            }
        }
    }

    val attemptLogin: () -> Unit = {
        keyboardController?.hide()
        val entered = keyInput.trim()
        val matchedKey = ALLOWED_LICENSE_KEYS.firstOrNull {
            it == entered || (it != ACCESS_KEY && it.equals(entered, ignoreCase = true))
        }
        when {
            matchedKey == null -> {
                triggerFail("Login failed")
            }
            existingBoundDevice != null && existingBoundDevice != currentDeviceId -> {
                triggerFail("Key locked to another device")
            }
            existingBoundKey != null && existingBoundKey != matchedKey && matchedKey != ACCESS_KEY -> {
                triggerFail("Device already bound to another key")
            }
            else -> {
                val editor = licensePrefs.edit().putString(PREF_SAVED_KEY, matchedKey)
                if (matchedKey != ACCESS_KEY) {
                    editor
                        .putString(PREF_BOUND_KEY, matchedKey)
                        .putString(PREF_BOUND_DEVICE, currentDeviceId)
                }
                editor.apply()
                errorMessage = null
                onLoginSuccess()
            }
        }
    }

    val pasteFromClipboard: () -> Unit = {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        val pasted = cm?.primaryClip?.getItemAt(0)?.coerceToText(context)?.toString()?.trim().orEmpty()
        if (pasted.isNotEmpty()) {
            keyInput = pasted
            errorMessage = null
        } else {
            Toast.makeText(context, "Clipboard is empty", Toast.LENGTH_SHORT).show()
        }
    }

    val openTelegramChannel: () -> Unit = {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(TELEGRAM_KEY_URL)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "Could not open Telegram link", Toast.LENGTH_SHORT).show()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        // Full-bleed looping background video
        LoopingVideoBackground(
            videoResId = R.raw.login_bg_video,
            isMuted = isMuted,
            modifier = Modifier.fillMaxSize(),
        )

        // Subtle atmospheric gradient scrim so the glass card & white text stay crisp
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.Black.copy(alpha = 0.25f),
                        0.45f to Color.Black.copy(alpha = 0.18f),
                        1f to Color.Black.copy(alpha = 0.42f),
                    ),
                ),
        )

        // Top-right mute/unmute toggle
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(top = 12.dp, end = 14.dp),
        ) {
            IconButton(
                onClick = { isMuted = !isMuted },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.35f))
                    .border(1.dp, Color.White.copy(alpha = 0.35f), CircleShape)
                    .testTag("login_mute_toggle"),
            ) {
                Icon(
                    imageVector = if (isMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = if (isMuted) "Unmute video" else "Mute video",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp),
                )
            }
        }

        // Centered glassmorphic key login card matching reference layout
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 400.dp)
                    .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color.White.copy(alpha = 0.14f))
                    .border(1.2.dp, Color.White.copy(alpha = 0.42f), RoundedCornerShape(28.dp))
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Key input row + Clipboard Paste icon
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (keyInput.isEmpty()) {
                            Text(
                                text = "ENTER YOUR KEY",
                                color = Color.White.copy(alpha = 0.92f),
                                fontSize = 19.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp,
                            )
                        }
                        BasicTextField(
                            value = keyInput,
                            onValueChange = {
                                keyInput = it
                                if (errorMessage != null) errorMessage = null
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.8.sp,
                            ),
                            cursorBrush = SolidColor(Color.White),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(onDone = { attemptLogin() }),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp)
                                .testTag("login_key_input"),
                        )
                    }
                    IconButton(
                        onClick = pasteFromClipboard,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("login_paste_btn"),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ContentPaste,
                            contentDescription = "Paste key",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }

                // Subtle inline error banner on wrong or bound key
                AnimatedVisibility(
                    visible = errorMessage != null,
                    enter = fadeIn(tween(180)),
                    exit = fadeOut(tween(140)),
                ) {
                    Surface(
                        color = Color(0xFFD32F2F).copy(alpha = 0.85f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                    ) {
                        Text(
                            text = errorMessage.orEmpty(),
                            color = Color.White,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 8.dp)
                                .testTag("login_error_text"),
                        )
                    }
                }

                // Saved / 1-device lock indicator badge
                if ((existingBoundKey != null && existingBoundDevice == currentDeviceId) || savedKey != null) {
                    val isBound = existingBoundKey != null && existingBoundDevice == currentDeviceId
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF16A34A).copy(alpha = 0.28f))
                            .border(1.dp, Color(0xFF86EFAC).copy(alpha = 0.65f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            tint = Color(0xFFDCFCE7),
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = if (isBound) {
                                "Saved • 1-Device Active • ${currentDeviceId.takeLast(6)}"
                            } else {
                                "Saved Key Ready • Tap LOGIN"
                            },
                            color = Color(0xFFDCFCE7),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Translucent pill LOGIN button
                GlassPillButton(
                    label = "LOGIN",
                    testTag = "login_submit_btn",
                    onClick = attemptLogin,
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Translucent pill GET KEY button (opens Telegram channel)
                GlassPillButton(
                    label = "GET KEY",
                    testTag = "login_get_key_btn",
                    onClick = openTelegramChannel,
                )
            }
        }
    }
}

@Composable
private fun GlassPillButton(
    label: String,
    testTag: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color.White.copy(alpha = 0.22f))
            .border(1.2.dp, Color.White.copy(alpha = 0.55f), RoundedCornerShape(30.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = Color.White.copy(alpha = 0.45f)),
                onClick = onClick,
            )
            .testTag(testTag),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.2.sp,
        )
    }
}

@Composable
private fun LoopingVideoBackground(
    videoResId: Int,
    isMuted: Boolean,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val mediaPlayerRef = remember { mutableStateOf<MediaPlayer?>(null) }

    // Update mute volume immediately when toggled
    DisposableEffect(isMuted, mediaPlayerRef.value) {
        val vol = if (isMuted) 0f else 1f
        try {
            mediaPlayerRef.value?.setVolume(vol, vol)
        } catch (_: Exception) {
        }
        onDispose {}
    }

    // Pause / resume with activity lifecycle and release cleanly
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            val mp = mediaPlayerRef.value ?: return@LifecycleEventObserver
            try {
                when (event) {
                    Lifecycle.Event.ON_PAUSE -> if (mp.isPlaying) mp.pause()
                    Lifecycle.Event.ON_RESUME -> if (!mp.isPlaying) mp.start()
                    else -> Unit
                }
            } catch (_: Exception) {
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            try {
                mediaPlayerRef.value?.stop()
                mediaPlayerRef.value?.release()
            } catch (_: Exception) {
            }
            mediaPlayerRef.value = null
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            TextureView(ctx).apply {
                val textureView = this
                surfaceTextureListener = object : TextureView.SurfaceTextureListener {
                    private var mpVideoWidth = 0
                    private var mpVideoHeight = 0

                    private fun applyCenterCrop(viewW: Int, viewH: Int) {
                        if (viewW <= 0 || viewH <= 0 || mpVideoWidth <= 0 || mpVideoHeight <= 0) return
                        val viewAspect = viewW.toFloat() / viewH.toFloat()
                        val videoAspect = mpVideoWidth.toFloat() / mpVideoHeight.toFloat()
                        val scaleX: Float
                        val scaleY: Float
                        if (videoAspect > viewAspect) {
                            scaleX = videoAspect / viewAspect
                            scaleY = 1f
                        } else {
                            scaleX = 1f
                            scaleY = viewAspect / videoAspect
                        }
                        val matrix = Matrix()
                        matrix.setScale(scaleX, scaleY, viewW / 2f, viewH / 2f)
                        textureView.setTransform(matrix)
                    }

                    override fun onSurfaceTextureAvailable(surfaceTexture: SurfaceTexture, width: Int, height: Int) {
                        try {
                            mediaPlayerRef.value?.release()
                            val mp = MediaPlayer().apply {
                                val uri = Uri.parse("android.resource://${ctx.packageName}/$videoResId")
                                setDataSource(ctx, uri)
                                setSurface(Surface(surfaceTexture))
                                isLooping = true
                                val vol = if (isMuted) 0f else 1f
                                setVolume(vol, vol)
                                setOnVideoSizeChangedListener { _, vw, vh ->
                                    mpVideoWidth = vw
                                    mpVideoHeight = vh
                                    applyCenterCrop(textureView.width, textureView.height)
                                }
                                setOnPreparedListener { player ->
                                    mpVideoWidth = player.videoWidth
                                    mpVideoHeight = player.videoHeight
                                    applyCenterCrop(textureView.width, textureView.height)
                                    player.start()
                                }
                                prepareAsync()
                            }
                            mediaPlayerRef.value = mp
                        } catch (_: Exception) {
                        }
                    }

                    override fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) {
                        applyCenterCrop(width, height)
                    }

                    override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean {
                        try {
                            mediaPlayerRef.value?.stop()
                            mediaPlayerRef.value?.release()
                        } catch (_: Exception) {
                        }
                        mediaPlayerRef.value = null
                        return true
                    }

                    override fun onSurfaceTextureUpdated(surface: SurfaceTexture) = Unit
                }
            }
        },
    )
}
