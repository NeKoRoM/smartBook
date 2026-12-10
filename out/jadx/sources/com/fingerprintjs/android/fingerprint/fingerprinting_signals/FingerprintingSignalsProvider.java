package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.InputDeviceDataSource;
import com.fingerprintjs.android.fingerprint.info_providers.MemInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSource;
import com.fingerprintjs.android.fingerprint.info_providers.SensorDataSource;
import com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.tools.IdentificationVersionExtensionsKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u008e\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B{\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010*\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010!*\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0002¢\u0006\u0004\b*\u0010+J)\u0010/\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0.2\u0006\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020$H\u0007¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020M8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010N\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010N\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010N\u001a\u0004\b^\u0010_R\u001b\u0010e\u001a\u00020a8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010N\u001a\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020f8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010N\u001a\u0004\b!\u0010hR\u001b\u0010n\u001a\u00020j8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010N\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010N\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010N\u001a\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020y8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bz\u0010N\u001a\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u00020}8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010N\u001a\u0004\bu\u0010\u007fR\u001f\u0010\u0084\u0001\u001a\u00030\u0081\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010N\u001a\u0005\b~\u0010\u0083\u0001R \u0010\u0089\u0001\u001a\u00030\u0085\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010N\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\u008d\u0001\u001a\u00030\u008a\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010N\u001a\u0005\bS\u0010\u008c\u0001R \u0010\u0091\u0001\u001a\u00030\u008e\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010N\u001a\u0006\b\u0086\u0001\u0010\u0090\u0001R \u0010\u0096\u0001\u001a\u00030\u0092\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0093\u0001\u0010N\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001f\u0010\u009a\u0001\u001a\u00030\u0097\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010N\u001a\u0005\bg\u0010\u0099\u0001R \u0010\u009f\u0001\u001a\u00030\u009b\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009c\u0001\u0010N\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010¤\u0001\u001a\u00030 \u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¡\u0001\u0010N\u001a\u0006\b¢\u0001\u0010£\u0001R \u0010¨\u0001\u001a\u00030¥\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0001\u0010N\u001a\u0006\b¡\u0001\u0010§\u0001R \u0010¬\u0001\u001a\u00030©\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bª\u0001\u0010N\u001a\u0006\b\u0082\u0001\u0010«\u0001R \u0010°\u0001\u001a\u00030\u00ad\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010N\u001a\u0006\b®\u0001\u0010¯\u0001R\u001f\u0010´\u0001\u001a\u00030±\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b²\u0001\u0010N\u001a\u0005\bk\u0010³\u0001R \u0010¸\u0001\u001a\u00030µ\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010N\u001a\u0006\b¶\u0001\u0010·\u0001R\u001f\u0010¼\u0001\u001a\u00030¹\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bº\u0001\u0010N\u001a\u0005\b]\u0010»\u0001R\u001f\u0010¿\u0001\u001a\u00030½\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bq\u0010N\u001a\u0006\b\u009c\u0001\u0010¾\u0001R\u001f\u0010Â\u0001\u001a\u00030À\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bv\u0010N\u001a\u0006\bº\u0001\u0010Á\u0001R \u0010Æ\u0001\u001a\u00030Ã\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¢\u0001\u0010N\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u001f\u0010Ê\u0001\u001a\u00030Ç\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bO\u0010N\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001f\u0010Í\u0001\u001a\u00030Ë\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bT\u0010N\u001a\u0006\b\u008b\u0001\u0010Ì\u0001R\u001e\u0010Ð\u0001\u001a\u00030Î\u00018GX\u0086\u0084\u0002¢\u0006\r\n\u0004\bc\u0010N\u001a\u0005\bX\u0010Ï\u0001R\u001f\u0010Ó\u0001\u001a\u00030Ñ\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\b!\u0010N\u001a\u0006\b\u0093\u0001\u0010Ò\u0001R \u0010Ø\u0001\u001a\u00030Ô\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÕ\u0001\u0010N\u001a\u0006\bÖ\u0001\u0010×\u0001R \u0010Ý\u0001\u001a\u00030Ù\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÚ\u0001\u0010N\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u001f\u0010à\u0001\u001a\u00030Þ\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÖ\u0001\u0010N\u001a\u0005\bb\u0010ß\u0001R \u0010ä\u0001\u001a\u00030á\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bâ\u0001\u0010N\u001a\u0006\b\u008f\u0001\u0010ã\u0001R \u0010ç\u0001\u001a\u00030å\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0001\u0010N\u001a\u0006\b¦\u0001\u0010æ\u0001R \u0010ê\u0001\u001a\u00030è\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b®\u0001\u0010N\u001a\u0006\b²\u0001\u0010é\u0001R\u001f\u0010í\u0001\u001a\u00030ë\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bl\u0010N\u001a\u0006\bâ\u0001\u0010ì\u0001R\u001f\u0010ñ\u0001\u001a\u00030î\u00018GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\b/\u0010N\u001a\u0006\bï\u0001\u0010ð\u0001R \u0010õ\u0001\u001a\u00030ò\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¶\u0001\u0010N\u001a\u0006\bó\u0001\u0010ô\u0001R \u0010ù\u0001\u001a\u00030ö\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bó\u0001\u0010N\u001a\u0006\b÷\u0001\u0010ø\u0001R \u0010ý\u0001\u001a\u00030ú\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bï\u0001\u0010N\u001a\u0006\bû\u0001\u0010ü\u0001R \u0010\u0080\u0002\u001a\u00030þ\u00018GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b÷\u0001\u0010N\u001a\u0006\bª\u0001\u0010ÿ\u0001R \u0010\u0084\u0002\u001a\u00030\u0081\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0002\u0010N\u001a\u0006\bÚ\u0001\u0010\u0083\u0002R\u001e\u0010\u0087\u0002\u001a\u00030\u0085\u00028GX\u0086\u0084\u0002¢\u0006\r\n\u0004\b^\u0010N\u001a\u0005\bp\u0010\u0086\u0002R\u001f\u0010\u008a\u0002\u001a\u00030\u0088\u00028GX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\bY\u0010N\u001a\u0006\bÕ\u0001\u0010\u0089\u0002R \u0010\u008d\u0002\u001a\u00030\u008b\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÛ\u0001\u0010N\u001a\u0006\b\u0098\u0001\u0010\u008c\u0002R \u0010\u0090\u0002\u001a\u00030\u008e\u00028GX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÄ\u0001\u0010N\u001a\u0006\b\u0082\u0002\u0010\u008f\u0002¨\u0006\u0091\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProvider;", "cpuInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;", "memInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSource;", "sensorsDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceDataSource;", "inputDeviceDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProvider;", "batteryInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;", "cameraInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProvider;", "gpuInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/OsBuildInfoProvider;", "osBuildInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProvider;", "codecInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProvider;", "deviceSecurityInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageManagerDataSource;", "packageManagerDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSource;", "settingsDataSource", "Lcom/fingerprintjs/android/fingerprint/info_providers/DevicePersonalizationInfoProvider;", "devicePersonalizationInfoProvider", "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProvider;", "fingerprintSensorInfoProvider", "<init>", "(Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSource;Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceDataSource;Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/OsBuildInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/PackageManagerDataSource;Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSource;Lcom/fingerprintjs/android/fingerprint/info_providers/DevicePersonalizationInfoProvider;Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProvider;)V", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "requiredVersion", "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "requiredStabilityLevel", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "signalFingerprintingInfo", "Lkotlin/Function0;", "signalFactory", "o", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;Lkotlin/jvm/functions/Function0;)Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "version", "stabilityLevel", "", "b0", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/util/List;", "a", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;", "c", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceDataSource;", "e", "Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProvider;", "f", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;", "g", "Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProvider;", "h", "Lcom/fingerprintjs/android/fingerprint/info_providers/OsBuildInfoProvider;", "i", "Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProvider;", "j", "Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProvider;", CampaignEx.JSON_KEY_AD_K, "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageManagerDataSource;", "l", "Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSource;", "m", "Lcom/fingerprintjs/android/fingerprint/info_providers/DevicePersonalizationInfoProvider;", C13832nb.f102296q, "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProvider;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ManufacturerNameSignal;", "Lkotlin/Lazy;", "Q", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ManufacturerNameSignal;", "manufacturerNameSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ModelNameSignal;", TtmlNode.TAG_P, "R", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ModelNameSignal;", "modelNameSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalRamSignal;", CampaignEx.JSON_KEY_AD_Q, "i0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalRamSignal;", "totalRamSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalInternalStorageSpaceSignal;", "r", "h0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TotalInternalStorageSpaceSignal;", "totalInternalStorageSpaceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoSignal;", "s", "S", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoSignal;", "procCpuInfoSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "t", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "procCpuInfoV2Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SensorsSignal;", "u", "a0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SensorsSignal;", "sensorsSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesSignal;", "v", "N", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesSignal;", "inputDevicesSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesV2Signal;", "w", "O", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/InputDevicesV2Signal;", "inputDevicesV2Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryHealthSignal;", "x", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryHealthSignal;", "batteryHealthSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryFullCapacitySignal;", "y", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/BatteryFullCapacitySignal;", "batteryFullCapacitySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CameraListSignal;", "z", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CameraListSignal;", "cameraListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/GlesVersionSignal;", "A", "L", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/GlesVersionSignal;", "glesVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AbiTypeSignal;", "B", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AbiTypeSignal;", "abiTypeSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CoresCountSignal;", "C", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CoresCountSignal;", "coresCountSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSignal;", "D", "J", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSignal;", "fingerprintSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AndroidVersionSignal;", "E", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AndroidVersionSignal;", "androidVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SdkVersionSignal;", "F", "Y", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SdkVersionSignal;", "sdkVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/KernelVersionSignal;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "P", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/KernelVersionSignal;", "kernelVersionSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EncryptionStatusSignal;", "H", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EncryptionStatusSignal;", "encryptionStatusSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CodecListSignal;", "I", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/CodecListSignal;", "codecListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SecurityProvidersSignal;", "Z", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SecurityProvidersSignal;", "securityProvidersSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsListSignal;", "K", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ApplicationsListSignal;", "applicationsListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal;", "c0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/SystemApplicationsListSignal;", "systemApplicationsListSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AdbEnabledSignal;", "M", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AdbEnabledSignal;", "adbEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DevelopmentSettingsEnabledSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DevelopmentSettingsEnabledSignal;", "developmentSettingsEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/HttpProxySignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/HttpProxySignal;", "httpProxySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TransitionAnimationScaleSignal;", "k0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TransitionAnimationScaleSignal;", "transitionAnimationScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/WindowAnimationScaleSignal;", "l0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/WindowAnimationScaleSignal;", "windowAnimationScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DataRoamingEnabledSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DataRoamingEnabledSignal;", "dataRoamingEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AccessibilityEnabledSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AccessibilityEnabledSignal;", "accessibilityEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultInputMethodSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultInputMethodSignal;", "defaultInputMethodSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RttCallingModeSignal;", "U", "W", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RttCallingModeSignal;", "rttCallingModeSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TouchExplorationEnabledSignal;", "V", "j0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TouchExplorationEnabledSignal;", "touchExplorationEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AlarmAlertPathSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AlarmAlertPathSignal;", "alarmAlertPathSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DateFormatSignal;", "X", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DateFormatSignal;", "dateFormatSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EndButtonBehaviourSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/EndButtonBehaviourSignal;", "endButtonBehaviourSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FontScaleSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FontScaleSignal;", "fontScaleSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ScreenOffTimeoutSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ScreenOffTimeoutSignal;", "screenOffTimeoutSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoReplaceEnabledSignal;", "e0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoReplaceEnabledSignal;", "textAutoReplaceEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoPunctuateSignal;", "d0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TextAutoPunctuateSignal;", "textAutoPunctuateSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/Time12Or24Signal;", "f0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/Time12Or24Signal;", "time12Or24Signal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/IsPinSecurityEnabledSignal;", "m0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/IsPinSecurityEnabledSignal;", "isPinSecurityEnabledSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSensorStatusSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintSensorStatusSignal;", "fingerprintSensorStatusSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RingtoneSourceSignal;", "g0", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RingtoneSourceSignal;", "ringtoneSourceSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AvailableLocalesSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/AvailableLocalesSignal;", "availableLocalesSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RegionCountrySignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/RegionCountrySignal;", "regionCountrySignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultLanguageSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/DefaultLanguageSignal;", "defaultLanguageSignal", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TimezoneSignal;", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/TimezoneSignal;", "timezoneSignal", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FingerprintingSignalsProvider {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Lazy glesVersionSignal;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Lazy abiTypeSignal;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Lazy coresCountSignal;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Lazy fingerprintSignal;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy androidVersionSignal;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final Lazy sdkVersionSignal;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Lazy kernelVersionSignal;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Lazy encryptionStatusSignal;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final Lazy codecListSignal;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Lazy securityProvidersSignal;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final Lazy applicationsListSignal;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final Lazy systemApplicationsListSignal;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Lazy adbEnabledSignal;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final Lazy developmentSettingsEnabledSignal;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final Lazy httpProxySignal;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final Lazy transitionAnimationScaleSignal;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final Lazy windowAnimationScaleSignal;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final Lazy dataRoamingEnabledSignal;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final Lazy accessibilityEnabledSignal;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final Lazy defaultInputMethodSignal;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final Lazy rttCallingModeSignal;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final Lazy touchExplorationEnabledSignal;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final Lazy alarmAlertPathSignal;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final Lazy dateFormatSignal;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final Lazy endButtonBehaviourSignal;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final Lazy fontScaleSignal;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CpuInfoProvider cpuInfoProvider;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private final Lazy screenOffTimeoutSignal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MemInfoProvider memInfoProvider;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private final Lazy textAutoReplaceEnabledSignal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SensorDataSource sensorsDataSource;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final Lazy textAutoPunctuateSignal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InputDeviceDataSource inputDeviceDataSource;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final Lazy time12Or24Signal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BatteryInfoProvider batteryInfoProvider;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private final Lazy isPinSecurityEnabledSignal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CameraInfoProvider cameraInfoProvider;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final Lazy fingerprintSensorStatusSignal;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final GpuInfoProvider gpuInfoProvider;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private final Lazy ringtoneSourceSignal;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final OsBuildInfoProvider osBuildInfoProvider;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final Lazy availableLocalesSignal;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CodecInfoProvider codecInfoProvider;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final Lazy regionCountrySignal;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DeviceSecurityInfoProvider deviceSecurityInfoProvider;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final Lazy defaultLanguageSignal;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final PackageManagerDataSource packageManagerDataSource;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final Lazy timezoneSignal;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final SettingsDataSource settingsDataSource;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DevicePersonalizationInfoProvider devicePersonalizationInfoProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FingerprintSensorInfoProvider fingerprintSensorInfoProvider;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy manufacturerNameSignal;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy modelNameSignal;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Lazy totalRamSignal;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy totalInternalStorageSpaceSignal;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy procCpuInfoSignal;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Lazy procCpuInfoV2Signal;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Lazy sensorsSignal;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy inputDevicesSignal;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Lazy inputDevicesV2Signal;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Lazy batteryHealthSignal;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy batteryFullCapacitySignal;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy cameraListSignal;

    public FingerprintingSignalsProvider(CpuInfoProvider cpuInfoProvider, MemInfoProvider memInfoProvider, SensorDataSource sensorsDataSource, InputDeviceDataSource inputDeviceDataSource, BatteryInfoProvider batteryInfoProvider, CameraInfoProvider cameraInfoProvider, GpuInfoProvider gpuInfoProvider, OsBuildInfoProvider osBuildInfoProvider, CodecInfoProvider codecInfoProvider, DeviceSecurityInfoProvider deviceSecurityInfoProvider, PackageManagerDataSource packageManagerDataSource, SettingsDataSource settingsDataSource, DevicePersonalizationInfoProvider devicePersonalizationInfoProvider, FingerprintSensorInfoProvider fingerprintSensorInfoProvider) {
        Intrinsics.m151744j(cpuInfoProvider, "cpuInfoProvider");
        Intrinsics.m151744j(memInfoProvider, "memInfoProvider");
        Intrinsics.m151744j(sensorsDataSource, "sensorsDataSource");
        Intrinsics.m151744j(inputDeviceDataSource, "inputDeviceDataSource");
        Intrinsics.m151744j(batteryInfoProvider, "batteryInfoProvider");
        Intrinsics.m151744j(cameraInfoProvider, "cameraInfoProvider");
        Intrinsics.m151744j(gpuInfoProvider, "gpuInfoProvider");
        Intrinsics.m151744j(osBuildInfoProvider, "osBuildInfoProvider");
        Intrinsics.m151744j(deviceSecurityInfoProvider, "deviceSecurityInfoProvider");
        Intrinsics.m151744j(packageManagerDataSource, "packageManagerDataSource");
        Intrinsics.m151744j(settingsDataSource, "settingsDataSource");
        Intrinsics.m151744j(devicePersonalizationInfoProvider, "devicePersonalizationInfoProvider");
        Intrinsics.m151744j(fingerprintSensorInfoProvider, "fingerprintSensorInfoProvider");
        this.cpuInfoProvider = cpuInfoProvider;
        this.memInfoProvider = memInfoProvider;
        this.sensorsDataSource = sensorsDataSource;
        this.inputDeviceDataSource = inputDeviceDataSource;
        this.batteryInfoProvider = batteryInfoProvider;
        this.cameraInfoProvider = cameraInfoProvider;
        this.gpuInfoProvider = gpuInfoProvider;
        this.osBuildInfoProvider = osBuildInfoProvider;
        this.codecInfoProvider = codecInfoProvider;
        this.deviceSecurityInfoProvider = deviceSecurityInfoProvider;
        this.packageManagerDataSource = packageManagerDataSource;
        this.settingsDataSource = settingsDataSource;
        this.devicePersonalizationInfoProvider = devicePersonalizationInfoProvider;
        this.fingerprintSensorInfoProvider = fingerprintSensorInfoProvider;
        this.manufacturerNameSignal = LazyKt.m150666b(new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$manufacturerNameSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManufacturerNameSignal invoke() {
                return new ManufacturerNameSignal(this.f72044g.osBuildInfoProvider.mo66279d());
            }
        });
        this.modelNameSignal = LazyKt.m150666b(new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$modelNameSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ModelNameSignal invoke() {
                return new ModelNameSignal(this.f72045g.osBuildInfoProvider.mo66280e());
            }
        });
        this.totalRamSignal = LazyKt.m150666b(new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalRamSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalRamSignal invoke() {
                return new TotalRamSignal(this.f72061g.memInfoProvider.mo66268a());
            }
        });
        this.totalInternalStorageSpaceSignal = LazyKt.m150666b(new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalInternalStorageSpaceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalInternalStorageSpaceSignal invoke() {
                return new TotalInternalStorageSpaceSignal(this.f72060g.memInfoProvider.mo66269b());
            }
        });
        this.procCpuInfoSignal = LazyKt.m150666b(new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoSignal invoke() {
                return new ProcCpuInfoSignal(this.f72046g.cpuInfoProvider.mo66224a());
            }
        });
        this.procCpuInfoV2Signal = LazyKt.m150666b(new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoV2Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoV2Signal invoke() {
                return new ProcCpuInfoV2Signal(this.f72047g.cpuInfoProvider.mo66227d());
            }
        });
        this.sensorsSignal = LazyKt.m150666b(new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sensorsSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SensorsSignal invoke() {
                return new SensorsSignal(this.f72054g.sensorsDataSource.mo66294a());
            }
        });
        this.inputDevicesSignal = LazyKt.m150666b(new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesSignal invoke() {
                return new InputDevicesSignal(this.f72040g.inputDeviceDataSource.mo66264a());
            }
        });
        this.inputDevicesV2Signal = LazyKt.m150666b(new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesV2Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesV2Signal invoke() {
                return new InputDevicesV2Signal(this.f72041g.inputDeviceDataSource.mo66264a());
            }
        });
        this.batteryHealthSignal = LazyKt.m150666b(new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryHealthSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryHealthSignal invoke() {
                return new BatteryHealthSignal(this.f71975g.batteryInfoProvider.mo66204b());
            }
        });
        this.batteryFullCapacitySignal = LazyKt.m150666b(new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryFullCapacitySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryFullCapacitySignal invoke() {
                return new BatteryFullCapacitySignal(this.f71974g.batteryInfoProvider.mo66203a());
            }
        });
        this.cameraListSignal = LazyKt.m150666b(new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$cameraListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CameraListSignal invoke() {
                return new CameraListSignal(this.f71976g.cameraInfoProvider.mo66211a());
            }
        });
        this.glesVersionSignal = LazyKt.m150666b(new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$glesVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GlesVersionSignal invoke() {
                return new GlesVersionSignal(this.f72038g.gpuInfoProvider.mo66259a());
            }
        });
        this.abiTypeSignal = LazyKt.m150666b(new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$abiTypeSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbiTypeSignal invoke() {
                return new AbiTypeSignal(this.f71967g.cpuInfoProvider.mo66225b());
            }
        });
        this.coresCountSignal = LazyKt.m150666b(new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$coresCountSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CoresCountSignal invoke() {
                return new CoresCountSignal(this.f71978g.cpuInfoProvider.mo66226c());
            }
        });
        this.fingerprintSignal = LazyKt.m150666b(new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSignal invoke() {
                return new FingerprintSignal(this.f71987g.osBuildInfoProvider.mo66277b());
            }
        });
        this.androidVersionSignal = LazyKt.m150666b(new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$androidVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidVersionSignal invoke() {
                return new AndroidVersionSignal(this.f71971g.osBuildInfoProvider.mo66278c());
            }
        });
        this.sdkVersionSignal = LazyKt.m150666b(new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sdkVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SdkVersionSignal invoke() {
                return new SdkVersionSignal(this.f72052g.osBuildInfoProvider.mo66276a());
            }
        });
        this.kernelVersionSignal = LazyKt.m150666b(new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$kernelVersionSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KernelVersionSignal invoke() {
                return new KernelVersionSignal(this.f72043g.osBuildInfoProvider.mo66281f());
            }
        });
        this.encryptionStatusSignal = LazyKt.m150666b(new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$encryptionStatusSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EncryptionStatusSignal invoke() {
                return new EncryptionStatusSignal(this.f71984g.deviceSecurityInfoProvider.mo66248b());
            }
        });
        this.codecListSignal = LazyKt.m150666b(new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$codecListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CodecListSignal invoke() {
                List listN;
                CodecInfoProvider codecInfoProvider2 = this.f71977g.codecInfoProvider;
                if (codecInfoProvider2 == null || (listN = codecInfoProvider2.mo66216a()) == null) {
                    listN = CollectionsKt.m151042n();
                }
                return new CodecListSignal(listN);
            }
        });
        this.securityProvidersSignal = LazyKt.m150666b(new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$securityProvidersSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SecurityProvidersSignal invoke() {
                return new SecurityProvidersSignal(this.f72053g.deviceSecurityInfoProvider.mo66249c());
            }
        });
        this.applicationsListSignal = LazyKt.m150666b(new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$applicationsListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ApplicationsListSignal invoke() {
                return new ApplicationsListSignal(this.f71972g.packageManagerDataSource.mo66289a());
            }
        });
        this.systemApplicationsListSignal = LazyKt.m150666b(new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$systemApplicationsListSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SystemApplicationsListSignal invoke() {
                return new SystemApplicationsListSignal(this.f72055g.packageManagerDataSource.mo66290b());
            }
        });
        this.adbEnabledSignal = LazyKt.m150666b(new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$adbEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AdbEnabledSignal invoke() {
                return new AdbEnabledSignal(this.f71969g.settingsDataSource.mo66309n());
            }
        });
        this.developmentSettingsEnabledSignal = LazyKt.m150666b(new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$developmentSettingsEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DevelopmentSettingsEnabledSignal invoke() {
                return new DevelopmentSettingsEnabledSignal(this.f71983g.settingsDataSource.mo66308m());
            }
        });
        this.httpProxySignal = LazyKt.m150666b(new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$httpProxySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HttpProxySignal invoke() {
                return new HttpProxySignal(this.f72039g.settingsDataSource.mo66307l());
            }
        });
        this.transitionAnimationScaleSignal = LazyKt.m150666b(new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$transitionAnimationScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransitionAnimationScaleSignal invoke() {
                return new TransitionAnimationScaleSignal(this.f72063g.settingsDataSource.mo66303h());
            }
        });
        this.windowAnimationScaleSignal = LazyKt.m150666b(new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$windowAnimationScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WindowAnimationScaleSignal invoke() {
                return new WindowAnimationScaleSignal(this.f72064g.settingsDataSource.mo66312q());
            }
        });
        this.dataRoamingEnabledSignal = LazyKt.m150666b(new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dataRoamingEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DataRoamingEnabledSignal invoke() {
                return new DataRoamingEnabledSignal(this.f71979g.settingsDataSource.mo66299d());
            }
        });
        this.accessibilityEnabledSignal = LazyKt.m150666b(new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$accessibilityEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AccessibilityEnabledSignal invoke() {
                return new AccessibilityEnabledSignal(this.f71968g.settingsDataSource.mo66302g());
            }
        });
        this.defaultInputMethodSignal = LazyKt.m150666b(new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultInputMethodSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultInputMethodSignal invoke() {
                return new DefaultInputMethodSignal(this.f71981g.settingsDataSource.mo66301f());
            }
        });
        this.rttCallingModeSignal = LazyKt.m150666b(new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$rttCallingModeSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RttCallingModeSignal invoke() {
                return new RttCallingModeSignal(this.f72050g.settingsDataSource.mo66310o());
            }
        });
        this.touchExplorationEnabledSignal = LazyKt.m150666b(new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$touchExplorationEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TouchExplorationEnabledSignal invoke() {
                return new TouchExplorationEnabledSignal(this.f72062g.settingsDataSource.mo66300e());
            }
        });
        this.alarmAlertPathSignal = LazyKt.m150666b(new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$alarmAlertPathSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AlarmAlertPathSignal invoke() {
                return new AlarmAlertPathSignal(this.f71970g.settingsDataSource.mo66311p());
            }
        });
        this.dateFormatSignal = LazyKt.m150666b(new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dateFormatSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DateFormatSignal invoke() {
                return new DateFormatSignal(this.f71980g.settingsDataSource.mo66296a());
            }
        });
        this.endButtonBehaviourSignal = LazyKt.m150666b(new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$endButtonBehaviourSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EndButtonBehaviourSignal invoke() {
                return new EndButtonBehaviourSignal(this.f71985g.settingsDataSource.mo66306k());
            }
        });
        this.fontScaleSignal = LazyKt.m150666b(new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fontScaleSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FontScaleSignal invoke() {
                return new FontScaleSignal(this.f71988g.settingsDataSource.mo66297b());
            }
        });
        this.screenOffTimeoutSignal = LazyKt.m150666b(new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$screenOffTimeoutSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScreenOffTimeoutSignal invoke() {
                return new ScreenOffTimeoutSignal(this.f72051g.settingsDataSource.mo66298c());
            }
        });
        this.textAutoReplaceEnabledSignal = LazyKt.m150666b(new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoReplaceEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoReplaceEnabledSignal invoke() {
                return new TextAutoReplaceEnabledSignal(this.f72057g.settingsDataSource.mo66305j());
            }
        });
        this.textAutoPunctuateSignal = LazyKt.m150666b(new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoPunctuateSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoPunctuateSignal invoke() {
                return new TextAutoPunctuateSignal(this.f72056g.settingsDataSource.mo66304i());
            }
        });
        this.time12Or24Signal = LazyKt.m150666b(new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$time12Or24Signal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Time12Or24Signal invoke() {
                return new Time12Or24Signal(this.f72058g.settingsDataSource.mo66313r());
            }
        });
        this.isPinSecurityEnabledSignal = LazyKt.m150666b(new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$isPinSecurityEnabledSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final IsPinSecurityEnabledSignal invoke() {
                return new IsPinSecurityEnabledSignal(this.f72042g.deviceSecurityInfoProvider.mo66247a());
            }
        });
        this.fingerprintSensorStatusSignal = LazyKt.m150666b(new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSensorStatusSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSensorStatusSignal invoke() {
                return new FingerprintSensorStatusSignal(this.f71986g.fingerprintSensorInfoProvider.getStatus().getStringDescription());
            }
        });
        this.ringtoneSourceSignal = LazyKt.m150666b(new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$ringtoneSourceSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RingtoneSourceSignal invoke() {
                return new RingtoneSourceSignal(this.f72049g.devicePersonalizationInfoProvider.mo66236a());
            }
        });
        this.availableLocalesSignal = LazyKt.m150666b(new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$availableLocalesSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AvailableLocalesSignal invoke() {
                return new AvailableLocalesSignal(ArraysKt.m151013y1(this.f71973g.devicePersonalizationInfoProvider.mo66237b()));
            }
        });
        this.regionCountrySignal = LazyKt.m150666b(new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$regionCountrySignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RegionCountrySignal invoke() {
                return new RegionCountrySignal(this.f72048g.devicePersonalizationInfoProvider.mo66238c());
            }
        });
        this.defaultLanguageSignal = LazyKt.m150666b(new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultLanguageSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultLanguageSignal invoke() {
                return new DefaultLanguageSignal(this.f71982g.devicePersonalizationInfoProvider.mo66239d());
            }
        });
        this.timezoneSignal = LazyKt.m150666b(new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$timezoneSignal$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TimezoneSignal invoke() {
                return new TimezoneSignal(this.f72059g.devicePersonalizationInfoProvider.timezone());
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private final FingerprintingSignal m65970o(Fingerprinter.Version requiredVersion, StabilityLevel requiredStabilityLevel, FingerprintingSignal.Info signalFingerprintingInfo, Function0 signalFactory) {
        if (signalFingerprintingInfo.getStabilityLevel().m66323b(requiredStabilityLevel) && IdentificationVersionExtensionsKt.m66473a(requiredVersion, signalFingerprintingInfo.getAddedInVersion(), signalFingerprintingInfo.getRemovedInVersion())) {
            return (FingerprintingSignal) signalFactory.invoke();
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final CoresCountSignal m65971A() {
        return (CoresCountSignal) this.coresCountSignal.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final DataRoamingEnabledSignal m65972B() {
        return (DataRoamingEnabledSignal) this.dataRoamingEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final DateFormatSignal m65973C() {
        return (DateFormatSignal) this.dateFormatSignal.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final DefaultInputMethodSignal m65974D() {
        return (DefaultInputMethodSignal) this.defaultInputMethodSignal.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final DefaultLanguageSignal m65975E() {
        return (DefaultLanguageSignal) this.defaultLanguageSignal.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final DevelopmentSettingsEnabledSignal m65976F() {
        return (DevelopmentSettingsEnabledSignal) this.developmentSettingsEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final EncryptionStatusSignal m65977G() {
        return (EncryptionStatusSignal) this.encryptionStatusSignal.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final EndButtonBehaviourSignal m65978H() {
        return (EndButtonBehaviourSignal) this.endButtonBehaviourSignal.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final FingerprintSensorStatusSignal m65979I() {
        return (FingerprintSensorStatusSignal) this.fingerprintSensorStatusSignal.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final FingerprintSignal m65980J() {
        return (FingerprintSignal) this.fingerprintSignal.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final FontScaleSignal m65981K() {
        return (FontScaleSignal) this.fontScaleSignal.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final GlesVersionSignal m65982L() {
        return (GlesVersionSignal) this.glesVersionSignal.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final HttpProxySignal m65983M() {
        return (HttpProxySignal) this.httpProxySignal.getValue();
    }

    /* JADX INFO: renamed from: N */
    public final InputDevicesSignal m65984N() {
        return (InputDevicesSignal) this.inputDevicesSignal.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final InputDevicesV2Signal m65985O() {
        return (InputDevicesV2Signal) this.inputDevicesV2Signal.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final KernelVersionSignal m65986P() {
        return (KernelVersionSignal) this.kernelVersionSignal.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final ManufacturerNameSignal m65987Q() {
        return (ManufacturerNameSignal) this.manufacturerNameSignal.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final ModelNameSignal m65988R() {
        return (ModelNameSignal) this.modelNameSignal.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final ProcCpuInfoSignal m65989S() {
        return (ProcCpuInfoSignal) this.procCpuInfoSignal.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final ProcCpuInfoV2Signal m65990T() {
        return (ProcCpuInfoV2Signal) this.procCpuInfoV2Signal.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final RegionCountrySignal m65991U() {
        return (RegionCountrySignal) this.regionCountrySignal.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final RingtoneSourceSignal m65992V() {
        return (RingtoneSourceSignal) this.ringtoneSourceSignal.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final RttCallingModeSignal m65993W() {
        return (RttCallingModeSignal) this.rttCallingModeSignal.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final ScreenOffTimeoutSignal m65994X() {
        return (ScreenOffTimeoutSignal) this.screenOffTimeoutSignal.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public final SdkVersionSignal m65995Y() {
        return (SdkVersionSignal) this.sdkVersionSignal.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final SecurityProvidersSignal m65996Z() {
        return (SecurityProvidersSignal) this.securityProvidersSignal.getValue();
    }

    /* JADX INFO: renamed from: a0 */
    public final SensorsSignal m65997a0() {
        return (SensorsSignal) this.sensorsSignal.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    public final List m65998b0(Fingerprinter.Version version, StabilityLevel stabilityLevel) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(stabilityLevel, "stabilityLevel");
        List<Pair> listQ = CollectionsKt.m151045q(TuplesKt.m150704a(ManufacturerNameSignal.INSTANCE.m66142a(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManufacturerNameSignal invoke() {
                return this.f71989g.m65987Q();
            }
        }), TuplesKt.m150704a(ModelNameSignal.INSTANCE.m66145a(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ModelNameSignal invoke() {
                return this.f72000g.m65988R();
            }
        }), TuplesKt.m150704a(TotalRamSignal.INSTANCE.m66193a(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalRamSignal invoke() {
                return this.f72011g.m66005i0();
            }
        }), TuplesKt.m150704a(TotalInternalStorageSpaceSignal.INSTANCE.m66190a(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TotalInternalStorageSpaceSignal invoke() {
                return this.f72022g.m66004h0();
            }
        }), TuplesKt.m150704a(ProcCpuInfoSignal.INSTANCE.m66148a(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoSignal invoke() {
                return this.f72033g.m65989S();
            }
        }), TuplesKt.m150704a(ProcCpuInfoV2Signal.INSTANCE.m66151a(), new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProcCpuInfoV2Signal invoke() {
                return this.f72034g.m65990T();
            }
        }), TuplesKt.m150704a(SensorsSignal.INSTANCE.m66172a(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SensorsSignal invoke() {
                return this.f72035g.m65997a0();
            }
        }), TuplesKt.m150704a(InputDevicesSignal.INSTANCE.m66130a(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesSignal invoke() {
                return this.f72036g.m65984N();
            }
        }), TuplesKt.m150704a(InputDevicesV2Signal.INSTANCE.m66133a(), new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InputDevicesV2Signal invoke() {
                return this.f72037g.m65985O();
            }
        }), TuplesKt.m150704a(BatteryHealthSignal.INSTANCE.m65916a(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryHealthSignal invoke() {
                return this.f71990g.m66018x();
            }
        }), TuplesKt.m150704a(BatteryFullCapacitySignal.INSTANCE.m65913a(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BatteryFullCapacitySignal invoke() {
                return this.f71991g.m66017w();
            }
        }), TuplesKt.m150704a(CameraListSignal.INSTANCE.m65919a(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CameraListSignal invoke() {
                return this.f71992g.m66019y();
            }
        }), TuplesKt.m150704a(GlesVersionSignal.INSTANCE.m66124a(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GlesVersionSignal invoke() {
                return this.f71993g.m65982L();
            }
        }), TuplesKt.m150704a(AbiTypeSignal.INSTANCE.m65892a(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbiTypeSignal invoke() {
                return this.f71994g.m66010p();
            }
        }), TuplesKt.m150704a(CoresCountSignal.INSTANCE.m65925a(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CoresCountSignal invoke() {
                return this.f71995g.m65971A();
            }
        }), TuplesKt.m150704a(FingerprintSignal.INSTANCE.m65952a(), new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSignal invoke() {
                return this.f71996g.m65980J();
            }
        }), TuplesKt.m150704a(AndroidVersionSignal.INSTANCE.m65904a(), new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidVersionSignal invoke() {
                return this.f71997g.m66014t();
            }
        }), TuplesKt.m150704a(SdkVersionSignal.INSTANCE.m66166a(), new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$18
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SdkVersionSignal invoke() {
                return this.f71998g.m65995Y();
            }
        }), TuplesKt.m150704a(KernelVersionSignal.INSTANCE.m66139a(), new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KernelVersionSignal invoke() {
                return this.f71999g.m65986P();
            }
        }), TuplesKt.m150704a(EncryptionStatusSignal.INSTANCE.m65943a(), new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EncryptionStatusSignal invoke() {
                return this.f72001g.m65977G();
            }
        }), TuplesKt.m150704a(CodecListSignal.INSTANCE.m65922a(), new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$21
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CodecListSignal invoke() {
                return this.f72002g.m66020z();
            }
        }), TuplesKt.m150704a(SecurityProvidersSignal.INSTANCE.m66169a(), new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SecurityProvidersSignal invoke() {
                return this.f72003g.m65996Z();
            }
        }), TuplesKt.m150704a(ApplicationsListSignal.INSTANCE.m65907a(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ApplicationsListSignal invoke() {
                return this.f72004g.m66015u();
            }
        }), TuplesKt.m150704a(SystemApplicationsListSignal.INSTANCE.m66175a(), new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$24
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SystemApplicationsListSignal invoke() {
                return this.f72005g.m65999c0();
            }
        }), TuplesKt.m150704a(AdbEnabledSignal.INSTANCE.m65898a(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$25
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AdbEnabledSignal invoke() {
                return this.f72006g.m66012r();
            }
        }), TuplesKt.m150704a(DevelopmentSettingsEnabledSignal.INSTANCE.m65940a(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$26
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DevelopmentSettingsEnabledSignal invoke() {
                return this.f72007g.m65976F();
            }
        }), TuplesKt.m150704a(HttpProxySignal.INSTANCE.m66127a(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$27
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HttpProxySignal invoke() {
                return this.f72008g.m65983M();
            }
        }), TuplesKt.m150704a(TransitionAnimationScaleSignal.INSTANCE.m66199a(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$28
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransitionAnimationScaleSignal invoke() {
                return this.f72009g.m66007k0();
            }
        }), TuplesKt.m150704a(WindowAnimationScaleSignal.INSTANCE.m66202a(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$29
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WindowAnimationScaleSignal invoke() {
                return this.f72010g.m66008l0();
            }
        }), TuplesKt.m150704a(DataRoamingEnabledSignal.INSTANCE.m65928a(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$30
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DataRoamingEnabledSignal invoke() {
                return this.f72012g.m65972B();
            }
        }), TuplesKt.m150704a(AccessibilityEnabledSignal.INSTANCE.m65895a(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$31
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AccessibilityEnabledSignal invoke() {
                return this.f72013g.m66011q();
            }
        }), TuplesKt.m150704a(DefaultInputMethodSignal.INSTANCE.m65934a(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$32
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultInputMethodSignal invoke() {
                return this.f72014g.m65974D();
            }
        }), TuplesKt.m150704a(RttCallingModeSignal.INSTANCE.m66160a(), new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$33
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RttCallingModeSignal invoke() {
                return this.f72015g.m65993W();
            }
        }), TuplesKt.m150704a(TouchExplorationEnabledSignal.INSTANCE.m66196a(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$34
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TouchExplorationEnabledSignal invoke() {
                return this.f72016g.m66006j0();
            }
        }), TuplesKt.m150704a(AlarmAlertPathSignal.INSTANCE.m65901a(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$35
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AlarmAlertPathSignal invoke() {
                return this.f72017g.m66013s();
            }
        }), TuplesKt.m150704a(DateFormatSignal.INSTANCE.m65931a(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$36
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DateFormatSignal invoke() {
                return this.f72018g.m65973C();
            }
        }), TuplesKt.m150704a(EndButtonBehaviourSignal.INSTANCE.m65946a(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$37
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EndButtonBehaviourSignal invoke() {
                return this.f72019g.m65978H();
            }
        }), TuplesKt.m150704a(FontScaleSignal.INSTANCE.m66121a(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$38
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FontScaleSignal invoke() {
                return this.f72020g.m65981K();
            }
        }), TuplesKt.m150704a(ScreenOffTimeoutSignal.INSTANCE.m66163a(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$39
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ScreenOffTimeoutSignal invoke() {
                return this.f72021g.m65994X();
            }
        }), TuplesKt.m150704a(TextAutoReplaceEnabledSignal.INSTANCE.m66181a(), new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$40
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoReplaceEnabledSignal invoke() {
                return this.f72023g.m66001e0();
            }
        }), TuplesKt.m150704a(TextAutoPunctuateSignal.INSTANCE.m66178a(), new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$41
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextAutoPunctuateSignal invoke() {
                return this.f72024g.m66000d0();
            }
        }), TuplesKt.m150704a(Time12Or24Signal.INSTANCE.m66184a(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$42
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Time12Or24Signal invoke() {
                return this.f72025g.m66002f0();
            }
        }), TuplesKt.m150704a(IsPinSecurityEnabledSignal.INSTANCE.m66136a(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$43
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final IsPinSecurityEnabledSignal invoke() {
                return this.f72026g.m66009m0();
            }
        }), TuplesKt.m150704a(FingerprintSensorStatusSignal.INSTANCE.m65949a(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$44
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSensorStatusSignal invoke() {
                return this.f72027g.m65979I();
            }
        }), TuplesKt.m150704a(RingtoneSourceSignal.INSTANCE.m66157a(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$45
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RingtoneSourceSignal invoke() {
                return this.f72028g.m65992V();
            }
        }), TuplesKt.m150704a(AvailableLocalesSignal.INSTANCE.m65910a(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$46
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AvailableLocalesSignal invoke() {
                return this.f72029g.m66016v();
            }
        }), TuplesKt.m150704a(RegionCountrySignal.INSTANCE.m66154a(), new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$47
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RegionCountrySignal invoke() {
                return this.f72030g.m65991U();
            }
        }), TuplesKt.m150704a(DefaultLanguageSignal.INSTANCE.m65937a(), new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$48
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DefaultLanguageSignal invoke() {
                return this.f72031g.m65975E();
            }
        }), TuplesKt.m150704a(TimezoneSignal.INSTANCE.m66187a(), new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$49
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TimezoneSignal invoke() {
                return this.f72032g.m66003g0();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listQ) {
            FingerprintingSignal fingerprintingSignalM65970o = m65970o(version, stabilityLevel, (FingerprintingSignal.Info) pair.m150681e(), (Function0) pair.m150682f());
            if (fingerprintingSignalM65970o != null) {
                arrayList.add(fingerprintingSignalM65970o);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public final SystemApplicationsListSignal m65999c0() {
        return (SystemApplicationsListSignal) this.systemApplicationsListSignal.getValue();
    }

    /* JADX INFO: renamed from: d0 */
    public final TextAutoPunctuateSignal m66000d0() {
        return (TextAutoPunctuateSignal) this.textAutoPunctuateSignal.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    public final TextAutoReplaceEnabledSignal m66001e0() {
        return (TextAutoReplaceEnabledSignal) this.textAutoReplaceEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: f0 */
    public final Time12Or24Signal m66002f0() {
        return (Time12Or24Signal) this.time12Or24Signal.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final TimezoneSignal m66003g0() {
        return (TimezoneSignal) this.timezoneSignal.getValue();
    }

    /* JADX INFO: renamed from: h0 */
    public final TotalInternalStorageSpaceSignal m66004h0() {
        return (TotalInternalStorageSpaceSignal) this.totalInternalStorageSpaceSignal.getValue();
    }

    /* JADX INFO: renamed from: i0 */
    public final TotalRamSignal m66005i0() {
        return (TotalRamSignal) this.totalRamSignal.getValue();
    }

    /* JADX INFO: renamed from: j0 */
    public final TouchExplorationEnabledSignal m66006j0() {
        return (TouchExplorationEnabledSignal) this.touchExplorationEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: k0 */
    public final TransitionAnimationScaleSignal m66007k0() {
        return (TransitionAnimationScaleSignal) this.transitionAnimationScaleSignal.getValue();
    }

    /* JADX INFO: renamed from: l0 */
    public final WindowAnimationScaleSignal m66008l0() {
        return (WindowAnimationScaleSignal) this.windowAnimationScaleSignal.getValue();
    }

    /* JADX INFO: renamed from: m0 */
    public final IsPinSecurityEnabledSignal m66009m0() {
        return (IsPinSecurityEnabledSignal) this.isPinSecurityEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final AbiTypeSignal m66010p() {
        return (AbiTypeSignal) this.abiTypeSignal.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final AccessibilityEnabledSignal m66011q() {
        return (AccessibilityEnabledSignal) this.accessibilityEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final AdbEnabledSignal m66012r() {
        return (AdbEnabledSignal) this.adbEnabledSignal.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final AlarmAlertPathSignal m66013s() {
        return (AlarmAlertPathSignal) this.alarmAlertPathSignal.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final AndroidVersionSignal m66014t() {
        return (AndroidVersionSignal) this.androidVersionSignal.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final ApplicationsListSignal m66015u() {
        return (ApplicationsListSignal) this.applicationsListSignal.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final AvailableLocalesSignal m66016v() {
        return (AvailableLocalesSignal) this.availableLocalesSignal.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final BatteryFullCapacitySignal m66017w() {
        return (BatteryFullCapacitySignal) this.batteryFullCapacitySignal.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final BatteryHealthSignal m66018x() {
        return (BatteryHealthSignal) this.batteryHealthSignal.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final CameraListSignal m66019y() {
        return (CameraListSignal) this.cameraListSignal.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final CodecListSignal m66020z() {
        return (CodecListSignal) this.codecListSignal.getValue();
    }
}
