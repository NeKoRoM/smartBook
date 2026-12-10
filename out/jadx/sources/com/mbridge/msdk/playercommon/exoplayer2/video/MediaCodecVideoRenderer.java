package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaFormatUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.TraceUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: loaded from: classes11.dex */
@TargetApi(16)
public class MediaCodecVideoRenderer extends MediaCodecRenderer {
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int MAX_PENDING_OUTPUT_STREAM_OFFSET_COUNT = 10;
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsAutoFrcWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private Surface dummySurface;
    private final VideoRendererEventListener.EventDispatcher eventDispatcher;
    private final VideoFrameReleaseTimeHelper frameReleaseTimeHelper;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastInputTimeUs;
    private long lastRenderTimeUs;
    private final int maxDroppedFramesToNotify;
    private long outputStreamOffsetUs;
    private int pendingOutputStreamOffsetCount;
    private final long[] pendingOutputStreamOffsetsUs;
    private final long[] pendingOutputStreamSwitchTimesUs;
    private float pendingPixelWidthHeightRatio;
    private int pendingRotationDegrees;
    private boolean renderedFirstFrame;
    private int reportedHeight;
    private float reportedPixelWidthHeightRatio;
    private int reportedUnappliedRotationDegrees;
    private int reportedWidth;
    private int scalingMode;
    private Surface surface;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i3, int i4, int i5) {
            this.width = i3;
            this.height = i4;
            this.inputSize = i5;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @TargetApi(23)
    private final class OnFrameRenderedListenerV23 implements MediaCodec.OnFrameRenderedListener {
        private OnFrameRenderedListenerV23(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public final void onFrameRendered(@NonNull MediaCodec mediaCodec, long j3, long j4) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener) {
                return;
            }
            mediaCodecVideoRenderer.maybeNotifyRenderedFirstFrame();
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0L);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j3) {
        this(context, mediaCodecSelector, j3, null, null, -1);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j3, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i3) {
        this(context, mediaCodecSelector, j3, null, false, handler, videoRendererEventListener, i3);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j3, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z2, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i3) {
        super(2, mediaCodecSelector, drmSessionManager, z2);
        this.allowedJoiningTimeMs = j3;
        this.maxDroppedFramesToNotify = i3;
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.frameReleaseTimeHelper = new VideoFrameReleaseTimeHelper(applicationContext);
        this.eventDispatcher = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.deviceNeedsAutoFrcWorkaround = deviceNeedsAutoFrcWorkaround();
        this.pendingOutputStreamOffsetsUs = new long[10];
        this.pendingOutputStreamSwitchTimesUs = new long[10];
        this.outputStreamOffsetUs = C16907C.TIME_UNSET;
        this.lastInputTimeUs = C16907C.TIME_UNSET;
        this.joiningDeadlineMs = C16907C.TIME_UNSET;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.pendingPixelWidthHeightRatio = -1.0f;
        this.scalingMode = 1;
        clearReportedVideoSize();
    }

    private static boolean areAdaptationCompatible(boolean z2, Format format, Format format2) {
        return format.sampleMimeType.equals(format2.sampleMimeType) && format.rotationDegrees == format2.rotationDegrees && (z2 || (format.width == format2.width && format.height == format2.height)) && Util.areEqual(format.colorInfo, format2.colorInfo);
    }

    private void clearRenderedFirstFrame() {
        MediaCodec codec;
        this.renderedFirstFrame = false;
        if (Util.SDK_INT < 23 || !this.tunneling || (codec = getCodec()) == null) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
    }

    private void clearReportedVideoSize() {
        this.reportedWidth = -1;
        this.reportedHeight = -1;
        this.reportedPixelWidthHeightRatio = -1.0f;
        this.reportedUnappliedRotationDegrees = -1;
    }

    @TargetApi(21)
    private static void configureTunnelingV21(MediaFormat mediaFormat, int i3) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i3);
    }

    private static boolean deviceNeedsAutoFrcWorkaround() {
        return Util.SDK_INT <= 22 && "foster".equals(Util.DEVICE) && "NVIDIA".equals(Util.MANUFACTURER);
    }

    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i3 = format.height;
        int i4 = format.width;
        boolean z2 = i3 > i4;
        int i5 = z2 ? i3 : i4;
        if (z2) {
            i3 = i4;
        }
        float f3 = i3 / i5;
        for (int i6 : STANDARD_LONG_EDGE_VIDEO_PX) {
            int i7 = (int) (i6 * f3);
            if (i6 <= i5 || i7 <= i3) {
                break;
            }
            if (Util.SDK_INT >= 21) {
                int i8 = z2 ? i7 : i6;
                if (!z2) {
                    i6 = i7;
                }
                Point pointAlignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i8, i6);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, format.frameRate)) {
                    return pointAlignVideoSizeV21;
                }
            } else {
                int iCeilDivide = Util.ceilDivide(i6, 16) * 16;
                int iCeilDivide2 = Util.ceilDivide(i7, 16) * 16;
                if (iCeilDivide * iCeilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                    int i9 = z2 ? iCeilDivide2 : iCeilDivide;
                    if (!z2) {
                        iCeilDivide = iCeilDivide2;
                    }
                    return new Point(i9, iCeilDivide);
                }
            }
        }
        return null;
    }

    private static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height);
        }
        int size = format.initializationData.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += format.initializationData.get(i3).length;
        }
        return format.maxInputSize + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    private static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, String str, int i3, int i4) {
        int iCeilDivide;
        int i5 = 4;
        if (i3 == -1 || i4 == -1) {
            return -1;
        }
        str.hashCode();
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iCeilDivide = i3 * i4;
                i5 = 2;
                return (iCeilDivide * 3) / (i5 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iCeilDivide = i3 * i4;
                return (iCeilDivide * 3) / (i5 * 2);
            case "video/avc":
                String str2 = Util.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.secure)))) {
                    return -1;
                }
                iCeilDivide = Util.ceilDivide(i3, 16) * Util.ceilDivide(i4, 16) * 256;
                i5 = 2;
                return (iCeilDivide * 3) / (i5 * 2);
            default:
                return -1;
        }
    }

    private static boolean isBufferLate(long j3) {
        return j3 < -30000;
    }

    private static boolean isBufferVeryLate(long j3) {
        return j3 < -500000;
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, jElapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = jElapsedRealtime;
        }
    }

    private void maybeNotifyVideoSizeChanged() {
        int i3 = this.currentWidth;
        if (i3 == -1 && this.currentHeight == -1) {
            return;
        }
        if (this.reportedWidth == i3 && this.reportedHeight == this.currentHeight && this.reportedUnappliedRotationDegrees == this.currentUnappliedRotationDegrees && this.reportedPixelWidthHeightRatio == this.currentPixelWidthHeightRatio) {
            return;
        }
        this.eventDispatcher.videoSizeChanged(i3, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
        this.reportedWidth = this.currentWidth;
        this.reportedHeight = this.currentHeight;
        this.reportedUnappliedRotationDegrees = this.currentUnappliedRotationDegrees;
        this.reportedPixelWidthHeightRatio = this.currentPixelWidthHeightRatio;
    }

    private void maybeRenotifyRenderedFirstFrame() {
        if (this.renderedFirstFrame) {
            this.eventDispatcher.renderedFirstFrame(this.surface);
        }
    }

    private void maybeRenotifyVideoSizeChanged() {
        int i3 = this.reportedWidth;
        if (i3 == -1 && this.reportedHeight == -1) {
            return;
        }
        this.eventDispatcher.videoSizeChanged(i3, this.reportedHeight, this.reportedUnappliedRotationDegrees, this.reportedPixelWidthHeightRatio);
    }

    private void setJoiningDeadlineMs() {
        this.joiningDeadlineMs = this.allowedJoiningTimeMs > 0 ? SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs : C16907C.TIME_UNSET;
    }

    @TargetApi(23)
    private static void setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    private void setSurface(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.dummySurface;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo codecInfo = getCodecInfo();
                if (codecInfo != null && shouldUseDummySurface(codecInfo)) {
                    surface = DummySurface.newInstanceV17(this.context, codecInfo.secure);
                    this.dummySurface = surface;
                }
            }
        }
        if (this.surface == surface) {
            if (surface == null || surface == this.dummySurface) {
                return;
            }
            maybeRenotifyVideoSizeChanged();
            maybeRenotifyRenderedFirstFrame();
            return;
        }
        this.surface = surface;
        int state = getState();
        if (state == 1 || state == 2) {
            MediaCodec codec = getCodec();
            if (Util.SDK_INT < 23 || codec == null || surface == null || this.codecNeedsSetOutputSurfaceWorkaround) {
                releaseCodec();
                maybeInitCodec();
            } else {
                setOutputSurfaceV23(codec, surface);
            }
        }
        if (surface == null || surface == this.dummySurface) {
            clearReportedVideoSize();
            clearRenderedFirstFrame();
            return;
        }
        maybeRenotifyVideoSizeChanged();
        clearRenderedFirstFrame();
        if (state == 2) {
            setJoiningDeadlineMs();
        }
    }

    private boolean shouldUseDummySurface(MediaCodecInfo mediaCodecInfo) {
        return Util.SDK_INT >= 23 && !this.tunneling && !codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) && (!mediaCodecInfo.secure || DummySurface.isSecureSupported(this.context));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        if (!areAdaptationCompatible(mediaCodecInfo.adaptive, format, format2)) {
            return 0;
        }
        int i3 = format2.width;
        CodecMaxValues codecMaxValues = this.codecMaxValues;
        if (i3 > codecMaxValues.width || format2.height > codecMaxValues.height || getMaxInputSize(mediaCodecInfo, format2) > this.codecMaxValues.inputSize) {
            return 0;
        }
        return format.initializationDataEquals(format2) ? 1 : 3;
    }

    /* JADX WARN: Code duplicated, block: B:370:0x059d  */
    /* JADX WARN: Code duplicated, block: B:385:0x05c8  */
    protected boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        int i3 = Util.SDK_INT;
        byte b3 = 0;
        byte b4 = Ascii.ESC;
        if (i3 >= 27 || str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                    String str2 = Util.DEVICE;
                    switch (str2.hashCode()) {
                        case -2144781245:
                            if (!str2.equals("GIONEE_SWW1609")) {
                                b4 = -1;
                            } else {
                                b4 = 39;
                            }
                            break;
                        case -2144781185:
                            if (!str2.equals("GIONEE_SWW1627")) {
                                b4 = -1;
                            } else {
                                b4 = 40;
                            }
                            break;
                        case -2144781160:
                            if (!str2.equals("GIONEE_SWW1631")) {
                                b4 = -1;
                            } else {
                                b4 = 41;
                            }
                            break;
                        case -2097309513:
                            if (!str2.equals("K50a40")) {
                                b4 = -1;
                            } else {
                                b4 = 57;
                            }
                            break;
                        case -2022874474:
                            if (!str2.equals("CP8676_I02")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.DLE;
                            }
                            break;
                        case -1978993182:
                            if (!str2.equals("NX541J")) {
                                b4 = -1;
                            } else {
                                b4 = 69;
                            }
                            break;
                        case -1978990237:
                            if (!str2.equals("NX573J")) {
                                b4 = -1;
                            } else {
                                b4 = 70;
                            }
                            break;
                        case -1936688988:
                            if (!str2.equals("PGN528")) {
                                b4 = -1;
                            } else {
                                b4 = 80;
                            }
                            break;
                        case -1936688066:
                            if (!str2.equals("PGN610")) {
                                b4 = -1;
                            } else {
                                b4 = 81;
                            }
                            break;
                        case -1936688065:
                            if (!str2.equals("PGN611")) {
                                b4 = -1;
                            } else {
                                b4 = 82;
                            }
                            break;
                        case -1931988508:
                            if (!str2.equals("AquaPowerM")) {
                                b4 = -1;
                            } else {
                                b4 = 10;
                            }
                            break;
                        case -1696512866:
                            if (!str2.equals("XT1663")) {
                                b4 = -1;
                            } else {
                                b4 = 115;
                            }
                            break;
                        case -1680025915:
                            if (!str2.equals("ComioS1")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52489SI;
                            }
                            break;
                        case -1615810839:
                            if (!str2.equals("Phantom6")) {
                                b4 = -1;
                            } else {
                                b4 = 83;
                            }
                            break;
                        case -1554255044:
                            if (!str2.equals("vernee_M5")) {
                                b4 = -1;
                            } else {
                                b4 = 108;
                            }
                            break;
                        case -1481772737:
                            if (!str2.equals("panell_dl")) {
                                b4 = -1;
                            } else {
                                b4 = 76;
                            }
                            break;
                        case -1481772730:
                            if (!str2.equals("panell_ds")) {
                                b4 = -1;
                            } else {
                                b4 = 77;
                            }
                            break;
                        case -1481772729:
                            if (!str2.equals("panell_dt")) {
                                b4 = -1;
                            } else {
                                b4 = 78;
                            }
                            break;
                        case -1320080169:
                            if (!str2.equals("GiONEE_GBL7319")) {
                                b4 = -1;
                            } else {
                                b4 = 37;
                            }
                            break;
                        case -1217592143:
                            if (!str2.equals("BRAVIA_ATV2")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52480CR;
                            }
                            break;
                        case -1180384755:
                            if (!str2.equals("iris60")) {
                                b4 = -1;
                            } else {
                                b4 = 53;
                            }
                            break;
                        case -1139198265:
                            if (!str2.equals("Slate_Pro")) {
                                b4 = -1;
                            } else {
                                b4 = 96;
                            }
                            break;
                        case -1052835013:
                            if (!str2.equals("namath")) {
                                b4 = -1;
                            } else {
                                b4 = 67;
                            }
                            break;
                        case -993250464:
                            if (!str2.equals("A10-70F")) {
                                b4 = -1;
                            } else {
                                b4 = 3;
                            }
                            break;
                        case -965403638:
                            if (!str2.equals("s905x018")) {
                                b4 = -1;
                            } else {
                                b4 = 98;
                            }
                            break;
                        case -958336948:
                            if (!str2.equals("ELUGA_Ray_X")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.SUB;
                            }
                            break;
                        case -879245230:
                            if (!str2.equals("tcl_eu")) {
                                b4 = -1;
                            } else {
                                b4 = 104;
                            }
                            break;
                        case -842500323:
                            if (!str2.equals("nicklaus_f")) {
                                b4 = -1;
                            } else {
                                b4 = 68;
                            }
                            break;
                        case -821392978:
                            if (!str2.equals("A7000-a")) {
                                b4 = -1;
                            } else {
                                b4 = 6;
                            }
                            break;
                        case -797483286:
                            if (!str2.equals("SVP-DTV15")) {
                                b4 = -1;
                            } else {
                                b4 = 97;
                            }
                            break;
                        case -794946968:
                            if (!str2.equals("watson")) {
                                b4 = -1;
                            } else {
                                b4 = 109;
                            }
                            break;
                        case -788334647:
                            if (!str2.equals("whyred")) {
                                b4 = -1;
                            } else {
                                b4 = 110;
                            }
                            break;
                        case -782144577:
                            if (!str2.equals("OnePlus5T")) {
                                b4 = -1;
                            } else {
                                b4 = 71;
                            }
                            break;
                        case -575125681:
                            if (!str2.equals("GiONEE_CBL7513")) {
                                b4 = -1;
                            } else {
                                b4 = 36;
                            }
                            break;
                        case -521118391:
                            if (!str2.equals("GIONEE_GBL7360")) {
                                b4 = -1;
                            } else {
                                b4 = 38;
                            }
                            break;
                        case -430914369:
                            if (!str2.equals("Pixi4-7_3G")) {
                                b4 = -1;
                            } else {
                                b4 = 84;
                            }
                            break;
                        case -290434366:
                            if (!str2.equals("taido_row")) {
                                b4 = -1;
                            } else {
                                b4 = 99;
                            }
                            break;
                        case -282781963:
                            if (!str2.equals("BLACK-1X")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52482FF;
                            }
                            break;
                        case -277133239:
                            if (!str2.equals("Z12_PRO")) {
                                b4 = -1;
                            } else {
                                b4 = 116;
                            }
                            break;
                        case -173639913:
                            if (!str2.equals("ELUGA_A3_Pro")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.ETB;
                            }
                            break;
                        case -56598463:
                            if (!str2.equals("woods_fn")) {
                                b4 = -1;
                            } else {
                                b4 = 112;
                            }
                            break;
                        case 2126:
                            if (!str2.equals("C1")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52490SO;
                            }
                            break;
                        case 2564:
                            if (!str2.equals("Q5")) {
                                b4 = -1;
                            } else {
                                b4 = 92;
                            }
                            break;
                        case 2715:
                            if (!str2.equals("V1")) {
                                b4 = -1;
                            } else {
                                b4 = 105;
                            }
                            break;
                        case 2719:
                            if (!str2.equals("V5")) {
                                b4 = -1;
                            } else {
                                b4 = 107;
                            }
                            break;
                        case 3483:
                            if (!str2.equals("mh")) {
                                b4 = -1;
                            } else {
                                b4 = 64;
                            }
                            break;
                        case 73405:
                            if (!str2.equals("JGZ")) {
                                b4 = -1;
                            } else {
                                b4 = 56;
                            }
                            break;
                        case 75739:
                            if (!str2.equals("M5c")) {
                                b4 = -1;
                            } else {
                                b4 = 60;
                            }
                            break;
                        case 76779:
                            if (!str2.equals("MX6")) {
                                b4 = -1;
                            } else {
                                b4 = 66;
                            }
                            break;
                        case 78669:
                            if (!str2.equals("P85")) {
                                b4 = -1;
                            } else {
                                b4 = 74;
                            }
                            break;
                        case 79305:
                            if (!str2.equals("PLE")) {
                                b4 = -1;
                            } else {
                                b4 = 86;
                            }
                            break;
                        case 80618:
                            if (!str2.equals("QX1")) {
                                b4 = -1;
                            } else {
                                b4 = 94;
                            }
                            break;
                        case 88274:
                            if (!str2.equals("Z80")) {
                                b4 = -1;
                            } else {
                                b4 = 117;
                            }
                            break;
                        case 98846:
                            if (!str2.equals("cv1")) {
                                b4 = -1;
                            } else {
                                b4 = 19;
                            }
                            break;
                        case 98848:
                            if (!str2.equals("cv3")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.DC4;
                            }
                            break;
                        case 99329:
                            if (!str2.equals("deb")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.NAK;
                            }
                            break;
                        case 101481:
                            if (!str2.equals("flo")) {
                                b4 = -1;
                            } else {
                                b4 = 35;
                            }
                            break;
                        case 1513190:
                            if (!str2.equals("1601")) {
                                b4 = -1;
                            } else {
                                b4 = 0;
                            }
                            break;
                        case 1514184:
                            if (!str2.equals("1713")) {
                                b4 = -1;
                            } else {
                                b4 = 1;
                            }
                            break;
                        case 1514185:
                            if (!str2.equals("1714")) {
                                b4 = -1;
                            } else {
                                b4 = 2;
                            }
                            break;
                        case 2436959:
                            if (!str2.equals("P681")) {
                                b4 = -1;
                            } else {
                                b4 = 73;
                            }
                            break;
                        case 2463773:
                            if (!str2.equals("Q350")) {
                                b4 = -1;
                            } else {
                                b4 = 88;
                            }
                            break;
                        case 2464648:
                            if (!str2.equals("Q427")) {
                                b4 = -1;
                            } else {
                                b4 = 90;
                            }
                            break;
                        case 2689555:
                            if (!str2.equals("XE2X")) {
                                b4 = -1;
                            } else {
                                b4 = 114;
                            }
                            break;
                        case 3351335:
                            if (!str2.equals("mido")) {
                                b4 = -1;
                            } else {
                                b4 = 65;
                            }
                            break;
                        case 3386211:
                            if (!str2.equals("p212")) {
                                b4 = -1;
                            } else {
                                b4 = 72;
                            }
                            break;
                        case 41325051:
                            if (!str2.equals("MEIZU_M5")) {
                                b4 = -1;
                            } else {
                                b4 = Utf8.REPLACEMENT_BYTE;
                            }
                            break;
                        case 55178625:
                            if (!str2.equals("Aura_Note_2")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52493VT;
                            }
                            break;
                        case 61542055:
                            if (!str2.equals("A1601")) {
                                b4 = -1;
                            } else {
                                b4 = 4;
                            }
                            break;
                        case 65355429:
                            if (!str2.equals("E5643")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.SYN;
                            }
                            break;
                        case 66214468:
                            if (!str2.equals("F3111")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52483FS;
                            }
                            break;
                        case 66214470:
                            if (!str2.equals("F3113")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52484GS;
                            }
                            break;
                        case 66214473:
                            if (!str2.equals("F3116")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52488RS;
                            }
                            break;
                        case 66215429:
                            if (!str2.equals("F3211")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52492US;
                            }
                            break;
                        case 66215431:
                            if (!str2.equals("F3213")) {
                                b4 = -1;
                            } else {
                                b4 = 32;
                            }
                            break;
                        case 66215433:
                            if (!str2.equals("F3215")) {
                                b4 = -1;
                            } else {
                                b4 = 33;
                            }
                            break;
                        case 66216390:
                            if (!str2.equals("F3311")) {
                                b4 = -1;
                            } else {
                                b4 = 34;
                            }
                            break;
                        case 76402249:
                            if (!str2.equals("PRO7S")) {
                                b4 = -1;
                            } else {
                                b4 = 87;
                            }
                            break;
                        case 76404105:
                            if (!str2.equals("Q4260")) {
                                b4 = -1;
                            } else {
                                b4 = 89;
                            }
                            break;
                        case 76404911:
                            if (!str2.equals("Q4310")) {
                                b4 = -1;
                            } else {
                                b4 = 91;
                            }
                            break;
                        case 80963634:
                            if (!str2.equals("V23GB")) {
                                b4 = -1;
                            } else {
                                b4 = 106;
                            }
                            break;
                        case 82882791:
                            if (!str2.equals("X3_HK")) {
                                b4 = -1;
                            } else {
                                b4 = 113;
                            }
                            break;
                        case 102844228:
                            if (!str2.equals("le_x6")) {
                                b4 = -1;
                            } else {
                                b4 = 58;
                            }
                            break;
                        case 165221241:
                            if (!str2.equals("A2016a40")) {
                                b4 = -1;
                            } else {
                                b4 = 5;
                            }
                            break;
                        case 182191441:
                            if (!str2.equals("CPY83_I00")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.DC2;
                            }
                            break;
                        case 245388979:
                            if (!str2.equals("marino_f")) {
                                b4 = -1;
                            } else {
                                b4 = 62;
                            }
                            break;
                        case 287431619:
                            if (!str2.equals("griffin")) {
                                b4 = -1;
                            } else {
                                b4 = 45;
                            }
                            break;
                        case 307593612:
                            if (!str2.equals("A7010a48")) {
                                b4 = -1;
                            } else {
                                b4 = 8;
                            }
                            break;
                        case 308517133:
                            if (!str2.equals("A7020a48")) {
                                b4 = -1;
                            } else {
                                b4 = 9;
                            }
                            break;
                        case 316215098:
                            if (!str2.equals("TB3-730F")) {
                                b4 = -1;
                            } else {
                                b4 = 100;
                            }
                            break;
                        case 316215116:
                            if (!str2.equals("TB3-730X")) {
                                b4 = -1;
                            } else {
                                b4 = 101;
                            }
                            break;
                        case 316246811:
                            if (!str2.equals("TB3-850F")) {
                                b4 = -1;
                            } else {
                                b4 = 102;
                            }
                            break;
                        case 316246818:
                            if (!str2.equals("TB3-850M")) {
                                b4 = -1;
                            } else {
                                b4 = 103;
                            }
                            break;
                        case 407160593:
                            if (!str2.equals("Pixi5-10_4G")) {
                                b4 = -1;
                            } else {
                                b4 = 85;
                            }
                            break;
                        case 507412548:
                            if (!str2.equals("QM16XE_U")) {
                                b4 = -1;
                            } else {
                                b4 = 93;
                            }
                            break;
                        case 793982701:
                            if (!str2.equals("GIONEE_WBL5708")) {
                                b4 = -1;
                            } else {
                                b4 = 42;
                            }
                            break;
                        case 794038622:
                            if (!str2.equals("GIONEE_WBL7365")) {
                                b4 = -1;
                            } else {
                                b4 = 43;
                            }
                            break;
                        case 794040393:
                            if (!str2.equals("GIONEE_WBL7519")) {
                                b4 = -1;
                            } else {
                                b4 = 44;
                            }
                            break;
                        case 835649806:
                            if (!str2.equals("manning")) {
                                b4 = -1;
                            } else {
                                b4 = 61;
                            }
                            break;
                        case 917340916:
                            if (!str2.equals("A7000plus")) {
                                b4 = -1;
                            } else {
                                b4 = 7;
                            }
                            break;
                        case 958008161:
                            if (!str2.equals("j2xlteins")) {
                                b4 = -1;
                            } else {
                                b4 = 55;
                            }
                            break;
                        case 1060579533:
                            if (!str2.equals("panell_d")) {
                                b4 = -1;
                            } else {
                                b4 = 75;
                            }
                            break;
                        case 1150207623:
                            if (!str2.equals("LS-5017")) {
                                b4 = -1;
                            } else {
                                b4 = 59;
                            }
                            break;
                        case 1176899427:
                            if (!str2.equals("itel_S41")) {
                                b4 = -1;
                            } else {
                                b4 = 54;
                            }
                            break;
                        case 1280332038:
                            if (!str2.equals("hwALE-H")) {
                                b4 = -1;
                            } else {
                                b4 = 47;
                            }
                            break;
                        case 1306947716:
                            if (!str2.equals("EverStar_S")) {
                                b4 = -1;
                            }
                            break;
                        case 1349174697:
                            if (!str2.equals("htc_e56ml_dtul")) {
                                b4 = -1;
                            } else {
                                b4 = 46;
                            }
                            break;
                        case 1522194893:
                            if (!str2.equals("woods_f")) {
                                b4 = -1;
                            } else {
                                b4 = 111;
                            }
                            break;
                        case 1691543273:
                            if (!str2.equals("CPH1609")) {
                                b4 = -1;
                            } else {
                                b4 = 17;
                            }
                            break;
                        case 1709443163:
                            if (!str2.equals("iball8735_9806")) {
                                b4 = -1;
                            } else {
                                b4 = 51;
                            }
                            break;
                        case 1865889110:
                            if (!str2.equals("santoni")) {
                                b4 = -1;
                            } else {
                                b4 = 95;
                            }
                            break;
                        case 1906253259:
                            if (!str2.equals("PB2-670M")) {
                                b4 = -1;
                            } else {
                                b4 = 79;
                            }
                            break;
                        case 1977196784:
                            if (!str2.equals("Infinix-X572")) {
                                b4 = -1;
                            } else {
                                b4 = 52;
                            }
                            break;
                        case 2029784656:
                            if (!str2.equals("HWBLN-H")) {
                                b4 = -1;
                            } else {
                                b4 = 48;
                            }
                            break;
                        case 2030379515:
                            if (!str2.equals("HWCAM-H")) {
                                b4 = -1;
                            } else {
                                b4 = 49;
                            }
                            break;
                        case 2047190025:
                            if (!str2.equals("ELUGA_Note")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.CAN;
                            }
                            break;
                        case 2047252157:
                            if (!str2.equals("ELUGA_Prim")) {
                                b4 = -1;
                            } else {
                                b4 = Ascii.f52481EM;
                            }
                            break;
                        case 2048319463:
                            if (!str2.equals("HWVNS-H")) {
                                b4 = -1;
                            } else {
                                b4 = 50;
                            }
                            break;
                        default:
                            b4 = -1;
                            break;
                    }
                    switch (b4) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        case 29:
                        case 30:
                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        case IronSourceConstants.SET_USER_ID /* 52 */:
                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        case 58:
                        case 59:
                        case C13864o6.f102389f /* 60 */:
                        case 61:
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        case 63:
                        case 64:
                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                        case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                        case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                        case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                        case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                        case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                        case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                        case 113:
                        case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                        case BuildConfig.API_LEVEL /* 115 */:
                        case 116:
                        case 117:
                            deviceNeedsSetOutputSurfaceWorkaround = true;
                            break;
                    }
                    String str3 = Util.MODEL;
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 2006354) {
                        if (iHashCode == 2006367 && str3.equals("AFTN")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                    } else if (!str3.equals("AFTA")) {
                        b3 = -1;
                    }
                    if (b3 == 0 || b3 == 1) {
                        deviceNeedsSetOutputSurfaceWorkaround = true;
                    }
                    evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException {
        CodecMaxValues codecMaxValues = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        this.codecMaxValues = codecMaxValues;
        MediaFormat mediaFormat = getMediaFormat(format, codecMaxValues, this.deviceNeedsAutoFrcWorkaround, this.tunnelingAudioSessionId);
        if (this.surface == null) {
            Assertions.checkState(shouldUseDummySurface(mediaCodecInfo));
            if (this.dummySurface == null) {
                this.dummySurface = DummySurface.newInstanceV17(this.context, mediaCodecInfo.secure);
            }
            this.surface = this.dummySurface;
        }
        mediaCodec.configure(mediaFormat, this.surface, mediaCrypto, 0);
        if (Util.SDK_INT < 23 || !this.tunneling) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(mediaCodec);
    }

    protected void dropOutputBuffer(MediaCodec mediaCodec, int i3, long j3) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i3, false);
        TraceUtil.endSection();
        updateDroppedBufferCounters(1);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void flushCodec() throws ExoPlaybackException {
        super.flushCodec();
        this.buffersInCodecCount = 0;
    }

    protected CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int iMax = format.width;
        int iMax2 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return new CodecMaxValues(iMax, iMax2, maxInputSize);
        }
        boolean z2 = false;
        for (Format format2 : formatArr) {
            if (areAdaptationCompatible(mediaCodecInfo.adaptive, format, format2)) {
                int i3 = format2.width;
                z2 |= i3 == -1 || format2.height == -1;
                iMax = Math.max(iMax, i3);
                iMax2 = Math.max(iMax2, format2.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format2));
            }
        }
        if (z2) {
            Log.w(TAG, "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point codecMaxSize = getCodecMaxSize(mediaCodecInfo, format);
            if (codecMaxSize != null) {
                iMax = Math.max(iMax, codecMaxSize.x);
                iMax2 = Math.max(iMax2, codecMaxSize.y);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format.sampleMimeType, iMax, iMax2));
                Log.w(TAG, "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, maxInputSize);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat getMediaFormat(Format format, CodecMaxValues codecMaxValues, boolean z2, int i3) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.sampleMimeType);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        mediaFormat.setInteger("max-width", codecMaxValues.width);
        mediaFormat.setInteger("max-height", codecMaxValues.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", codecMaxValues.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        }
        if (z2) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i3 != 0) {
            configureTunnelingV21(mediaFormat, i3);
        }
        return mediaFormat;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer, com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) throws ExoPlaybackException {
        if (i3 == 1) {
            setSurface((Surface) obj);
            return;
        }
        if (i3 != 4) {
            super.handleMessage(i3, obj);
            return;
        }
        this.scalingMode = ((Integer) obj).intValue();
        MediaCodec codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.Renderer
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.renderedFirstFrame || (((surface = this.dummySurface) != null && this.surface == surface) || getCodec() == null || this.tunneling))) {
            this.joiningDeadlineMs = C16907C.TIME_UNSET;
            return true;
        }
        if (this.joiningDeadlineMs == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
        }
        this.joiningDeadlineMs = C16907C.TIME_UNSET;
        return false;
    }

    protected boolean maybeDropBuffersToKeyframe(MediaCodec mediaCodec, int i3, long j3, long j4) throws ExoPlaybackException {
        int iSkipSource = skipSource(j4);
        if (iSkipSource == 0) {
            return false;
        }
        this.decoderCounters.droppedToKeyframeCount++;
        updateDroppedBufferCounters(this.buffersInCodecCount + iSkipSource);
        flushCodec();
        return true;
    }

    void maybeNotifyRenderedFirstFrame() {
        if (this.renderedFirstFrame) {
            return;
        }
        this.renderedFirstFrame = true;
        this.eventDispatcher.renderedFirstFrame(this.surface);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onCodecInitialized(String str, long j3, long j4) {
        this.eventDispatcher.decoderInitialized(str, j3, j4);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onDisabled() {
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.pendingPixelWidthHeightRatio = -1.0f;
        this.outputStreamOffsetUs = C16907C.TIME_UNSET;
        this.lastInputTimeUs = C16907C.TIME_UNSET;
        this.pendingOutputStreamOffsetCount = 0;
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.frameReleaseTimeHelper.disable();
        this.tunnelingOnFrameRenderedListener = null;
        this.tunneling = false;
        try {
            super.onDisabled();
        } finally {
            this.decoderCounters.ensureUpdated();
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onEnabled(boolean z2) throws ExoPlaybackException {
        super.onEnabled(z2);
        int i3 = getConfiguration().tunnelingAudioSessionId;
        this.tunnelingAudioSessionId = i3;
        this.tunneling = i3 != 0;
        this.eventDispatcher.enabled(this.decoderCounters);
        this.frameReleaseTimeHelper.enable();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onInputFormatChanged(Format format) throws ExoPlaybackException {
        super.onInputFormatChanged(format);
        this.eventDispatcher.inputFormatChanged(format);
        this.pendingPixelWidthHeightRatio = format.pixelWidthHeightRatio;
        this.pendingRotationDegrees = format.rotationDegrees;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z2 = mediaFormat.containsKey(KEY_CROP_RIGHT) && mediaFormat.containsKey(KEY_CROP_LEFT) && mediaFormat.containsKey(KEY_CROP_BOTTOM) && mediaFormat.containsKey(KEY_CROP_TOP);
        this.currentWidth = z2 ? (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
        int integer = z2 ? (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
        this.currentHeight = integer;
        float f3 = this.pendingPixelWidthHeightRatio;
        this.currentPixelWidthHeightRatio = f3;
        if (Util.SDK_INT >= 21) {
            int i3 = this.pendingRotationDegrees;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.currentWidth;
                this.currentWidth = integer;
                this.currentHeight = i4;
                this.currentPixelWidthHeightRatio = 1.0f / f3;
            }
        } else {
            this.currentUnappliedRotationDegrees = this.pendingRotationDegrees;
        }
        mediaCodec.setVideoScalingMode(this.scalingMode);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onPositionReset(long j3, boolean z2) throws ExoPlaybackException {
        super.onPositionReset(j3, z2);
        clearRenderedFirstFrame();
        this.initialPositionUs = C16907C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        this.lastInputTimeUs = C16907C.TIME_UNSET;
        int i3 = this.pendingOutputStreamOffsetCount;
        if (i3 != 0) {
            this.outputStreamOffsetUs = this.pendingOutputStreamOffsetsUs[i3 - 1];
            this.pendingOutputStreamOffsetCount = 0;
        }
        if (z2) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = C16907C.TIME_UNSET;
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void onProcessedOutputBuffer(long j3) {
        this.buffersInCodecCount--;
        while (true) {
            int i3 = this.pendingOutputStreamOffsetCount;
            if (i3 == 0 || j3 < this.pendingOutputStreamSwitchTimesUs[0]) {
                return;
            }
            long[] jArr = this.pendingOutputStreamOffsetsUs;
            this.outputStreamOffsetUs = jArr[0];
            int i4 = i3 - 1;
            this.pendingOutputStreamOffsetCount = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
            long[] jArr2 = this.pendingOutputStreamSwitchTimesUs;
            System.arraycopy(jArr2, 1, jArr2, 0, this.pendingOutputStreamOffsetCount);
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        this.buffersInCodecCount++;
        this.lastInputTimeUs = Math.max(decoderInputBuffer.timeUs, this.lastInputTimeUs);
        if (Util.SDK_INT >= 23 || !this.tunneling) {
            return;
        }
        maybeNotifyRenderedFirstFrame();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer, com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onStopped() {
        this.joiningDeadlineMs = C16907C.TIME_UNSET;
        maybeNotifyDroppedFrames();
        super.onStopped();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
    protected void onStreamChanged(Format[] formatArr, long j3) throws ExoPlaybackException {
        if (this.outputStreamOffsetUs == C16907C.TIME_UNSET) {
            this.outputStreamOffsetUs = j3;
        } else {
            int i3 = this.pendingOutputStreamOffsetCount;
            if (i3 == this.pendingOutputStreamOffsetsUs.length) {
                Log.w(TAG, "Too many stream changes, so dropping offset: " + this.pendingOutputStreamOffsetsUs[this.pendingOutputStreamOffsetCount - 1]);
            } else {
                this.pendingOutputStreamOffsetCount = i3 + 1;
            }
            long[] jArr = this.pendingOutputStreamOffsetsUs;
            int i4 = this.pendingOutputStreamOffsetCount;
            jArr[i4 - 1] = j3;
            this.pendingOutputStreamSwitchTimesUs[i4 - 1] = this.lastInputTimeUs;
        }
        super.onStreamChanged(formatArr, j3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean processOutputBuffer(long j3, long j4, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i3, int i4, long j5, boolean z2) throws ExoPlaybackException {
        if (this.initialPositionUs == C16907C.TIME_UNSET) {
            this.initialPositionUs = j3;
        }
        long j6 = j5 - this.outputStreamOffsetUs;
        if (z2) {
            skipOutputBuffer(mediaCodec, i3, j6);
            return true;
        }
        long j7 = j5 - j3;
        if (this.surface == this.dummySurface) {
            if (!isBufferLate(j7)) {
                return false;
            }
            skipOutputBuffer(mediaCodec, i3, j6);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        boolean z3 = getState() == 2;
        if (!this.renderedFirstFrame || (z3 && shouldForceRenderOutputBuffer(j7, jElapsedRealtime - this.lastRenderTimeUs))) {
            if (Util.SDK_INT >= 21) {
                renderOutputBufferV21(mediaCodec, i3, j6, System.nanoTime());
                return true;
            }
            renderOutputBuffer(mediaCodec, i3, j6);
            return true;
        }
        if (z3 && j3 != this.initialPositionUs) {
            long jNanoTime = System.nanoTime();
            long jAdjustReleaseTime = this.frameReleaseTimeHelper.adjustReleaseTime(j5, ((j7 - (jElapsedRealtime - j4)) * 1000) + jNanoTime);
            long j8 = (jAdjustReleaseTime - jNanoTime) / 1000;
            if (shouldDropBuffersToKeyframe(j8, j4) && maybeDropBuffersToKeyframe(mediaCodec, i3, j6, j3)) {
                return false;
            }
            if (shouldDropOutputBuffer(j8, j4)) {
                dropOutputBuffer(mediaCodec, i3, j6);
                return true;
            }
            if (Util.SDK_INT >= 21) {
                if (j8 < 50000) {
                    renderOutputBufferV21(mediaCodec, i3, j6, jAdjustReleaseTime);
                    return true;
                }
            } else if (j8 < 30000) {
                if (j8 > 11000) {
                    try {
                        Thread.sleep((j8 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                renderOutputBuffer(mediaCodec, i3, j6);
                return true;
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void releaseCodec() {
        Surface surface;
        try {
            super.releaseCodec();
            this.buffersInCodecCount = 0;
            surface = this.dummySurface;
            if (surface != null) {
                if (this.surface == surface) {
                    this.surface = null;
                }
            }
        } finally {
            this.buffersInCodecCount = 0;
            if (this.dummySurface != null) {
                Surface surface2 = this.surface;
                surface = this.dummySurface;
                if (surface2 == surface) {
                    this.surface = null;
                }
                surface.release();
                this.dummySurface = null;
            }
        }
    }

    protected void renderOutputBuffer(MediaCodec mediaCodec, int i3, long j3) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i3, true);
        TraceUtil.endSection();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    @TargetApi(21)
    protected void renderOutputBufferV21(MediaCodec mediaCodec, int i3, long j3, long j4) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i3, j4);
        TraceUtil.endSection();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    protected boolean shouldDropBuffersToKeyframe(long j3, long j4) {
        return isBufferVeryLate(j3);
    }

    protected boolean shouldDropOutputBuffer(long j3, long j4) {
        return isBufferLate(j3);
    }

    protected boolean shouldForceRenderOutputBuffer(long j3, long j4) {
        return isBufferLate(j3) && j4 > 100000;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return this.surface != null || shouldUseDummySurface(mediaCodecInfo);
    }

    protected void skipOutputBuffer(MediaCodec mediaCodec, int i3, long j3) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i3, false);
        TraceUtil.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
    protected int supportsFormat(MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z2;
        int i3;
        int i4;
        String str = format.sampleMimeType;
        if (!MimeTypes.isVideo(str)) {
            return 0;
        }
        DrmInitData drmInitData = format.drmInitData;
        if (drmInitData != null) {
            z2 = false;
            for (int i5 = 0; i5 < drmInitData.schemeDataCount; i5++) {
                z2 |= drmInitData.get(i5).requiresSecureDecryption;
            }
        } else {
            z2 = false;
        }
        MediaCodecInfo decoderInfo = mediaCodecSelector.getDecoderInfo(str, z2);
        if (decoderInfo == null) {
            return (!z2 || mediaCodecSelector.getDecoderInfo(str, false) == null) ? 1 : 2;
        }
        if (!BaseRenderer.supportsFormatDrm(drmSessionManager, drmInitData)) {
            return 2;
        }
        boolean zIsCodecSupported = decoderInfo.isCodecSupported(format.codecs);
        if (zIsCodecSupported && (i3 = format.width) > 0 && (i4 = format.height) > 0) {
            if (Util.SDK_INT >= 21) {
                zIsCodecSupported = decoderInfo.isVideoSizeAndRateSupportedV21(i3, i4, format.frameRate);
            } else {
                boolean z3 = i3 * i4 <= MediaCodecUtil.maxH264DecodableFrameSize();
                if (!z3) {
                    Log.d(TAG, "FalseCheck [legacyFrameSize, " + format.width + "x" + format.height + "] [" + Util.DEVICE_DEBUG_INFO + C14170v8.i.f104248e);
                }
                zIsCodecSupported = z3;
            }
        }
        return (zIsCodecSupported ? 4 : 3) | (decoderInfo.adaptive ? 16 : 8) | (decoderInfo.tunneling ? 32 : 0);
    }

    protected void updateDroppedBufferCounters(int i3) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedBufferCount += i3;
        this.droppedFrames += i3;
        int i4 = this.consecutiveDroppedFrameCount + i3;
        this.consecutiveDroppedFrameCount = i4;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i4, decoderCounters.maxConsecutiveDroppedBufferCount);
        if (this.droppedFrames >= this.maxDroppedFramesToNotify) {
            maybeNotifyDroppedFrames();
        }
    }
}
