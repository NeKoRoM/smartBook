package com.fingerprintjs.android.fingerprint;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.os.Environment;
import android.os.StatFs;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import com.fingerprintjs.android.fingerprint.device_id_providers.AndroidIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.MediaDrmIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.InputDevicesDataSourceImpl;
import com.fingerprintjs.android.fingerprint.info_providers.MemInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl;
import com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl;
import com.fingerprintjs.android.fingerprint.info_providers.SensorDataSourceImpl;
import com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl;
import com.fingerprintjs.android.fingerprint.tools.hashers.Hasher;
import com.fingerprintjs.android.fingerprint.tools.hashers.MurMur3x64x128Hasher;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010G¨\u0006I"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/FingerprinterFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter;", "a", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/Fingerprinter;", CampaignEx.JSON_KEY_AD_K, "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProviderImpl;", "f", "()Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;", CampaignEx.JSON_KEY_AD_Q, "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;", "Lcom/fingerprintjs/android/fingerprint/info_providers/OsBuildInfoProviderImpl;", "r", "()Lcom/fingerprintjs/android/fingerprint/info_providers/OsBuildInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;", C13832nb.f102296q, "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/MediaDrmIdProvider;", TtmlNode.TAG_P, "()Lcom/fingerprintjs/android/fingerprint/device_id_providers/MediaDrmIdProvider;", "Lcom/fingerprintjs/android/fingerprint/device_id_providers/AndroidIdProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/device_id_providers/AndroidIdProvider;", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSourceImpl;", "t", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/SensorDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDevicesDataSourceImpl;", "o", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/InputDevicesDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageManagerDataSourceImpl;", "s", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/PackageManagerDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSourceImpl;", "u", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/DevicePersonalizationInfoProviderImpl;", "h", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/DevicePersonalizationInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProviderImpl;", "j", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProviderImpl;", "i", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProviderImpl;", "e", "()Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProviderImpl;", "c", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;", "Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProviderImpl;", "m", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "l", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignalsProvider;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;", "g", "(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignalsProvider;", "Lcom/fingerprintjs/android/fingerprint/Configuration;", "Lcom/fingerprintjs/android/fingerprint/Configuration;", "configuration", "Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;", "Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;", "hasher", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FingerprinterFactory {

    /* JADX INFO: renamed from: a */
    public static final FingerprinterFactory f71762a = new FingerprinterFactory();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Configuration configuration = new Configuration(Fingerprinter.Version.INSTANCE.m65837b().getIntValue(), null, 2, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static Hasher hasher = new MurMur3x64x128Hasher();

    private FingerprinterFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static final Fingerprinter m65839a(Context context) {
        Intrinsics.m151744j(context, "context");
        return f71762a.m65849k(context);
    }

    /* JADX INFO: renamed from: b */
    private final AndroidIdProvider m65840b(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.m151741g(contentResolver);
        return new AndroidIdProvider(contentResolver);
    }

    /* JADX INFO: renamed from: c */
    private final BatteryInfoProviderImpl m65841c(Context context) {
        return new BatteryInfoProviderImpl(context);
    }

    /* JADX INFO: renamed from: d */
    private final CameraInfoProvider m65842d() {
        return new CameraInfoProviderImpl();
    }

    /* JADX INFO: renamed from: e */
    private final CodecInfoProviderImpl m65843e() {
        return new CodecInfoProviderImpl(new MediaCodecList(1));
    }

    /* JADX INFO: renamed from: f */
    private final CpuInfoProviderImpl m65844f() {
        return new CpuInfoProviderImpl();
    }

    /* JADX INFO: renamed from: g */
    private final DeviceIdSignalsProvider m65845g(Context context) {
        return new DeviceIdSignalsProvider(m65852n(context), m65840b(context), m65854p());
    }

    /* JADX INFO: renamed from: h */
    private final DevicePersonalizationInfoProviderImpl m65846h(Context context) {
        RingtoneManager ringtoneManager = new RingtoneManager(context);
        AssetManager assets = context.getAssets();
        Intrinsics.m151743i(assets, "context.assets");
        android.content.res.Configuration configuration2 = context.getResources().getConfiguration();
        Intrinsics.m151743i(configuration2, "context.resources.configuration");
        return new DevicePersonalizationInfoProviderImpl(ringtoneManager, assets, configuration2);
    }

    /* JADX INFO: renamed from: i */
    private final DeviceSecurityInfoProviderImpl m65847i(Context context) {
        Object systemService = context.getSystemService("device_policy");
        DevicePolicyManager devicePolicyManager = systemService instanceof DevicePolicyManager ? (DevicePolicyManager) systemService : null;
        Object systemService2 = context.getSystemService("keyguard");
        return new DeviceSecurityInfoProviderImpl(devicePolicyManager, systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null);
    }

    /* JADX INFO: renamed from: j */
    private final FingerprintSensorInfoProviderImpl m65848j(Context context) {
        FingerprintManagerCompat fingerprintManagerCompatM27266a = FingerprintManagerCompat.m27266a(context);
        Intrinsics.m151743i(fingerprintManagerCompatM27266a, "from(context)");
        return new FingerprintSensorInfoProviderImpl(fingerprintManagerCompatM27266a);
    }

    /* JADX INFO: renamed from: k */
    private final Fingerprinter m65849k(Context context) {
        return new Fingerprinter(null, m65850l(context), m65845g(context));
    }

    /* JADX INFO: renamed from: l */
    private final FingerprintingSignalsProvider m65850l(Context context) {
        return new FingerprintingSignalsProvider(m65844f(), m65855q(context), m65858t(context), m65853o(context), m65841c(context), m65842d(), m65851m(context), m65856r(), m65843e(), m65847i(context), m65857s(context), m65859u(context), m65846h(context), m65848j(context));
    }

    /* JADX INFO: renamed from: m */
    private final GpuInfoProviderImpl m65851m(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return new GpuInfoProviderImpl((ActivityManager) systemService);
    }

    /* JADX INFO: renamed from: n */
    private final GsfIdProvider m65852n(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.m151741g(contentResolver);
        return new GsfIdProvider(contentResolver);
    }

    /* JADX INFO: renamed from: o */
    private final InputDevicesDataSourceImpl m65853o(Context context) {
        Object systemService = context.getSystemService("input");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
        return new InputDevicesDataSourceImpl((InputManager) systemService);
    }

    /* JADX INFO: renamed from: p */
    private final MediaDrmIdProvider m65854p() {
        return new MediaDrmIdProvider();
    }

    /* JADX INFO: renamed from: q */
    private final MemInfoProvider m65855q(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        StatFs statFs2 = null;
        File externalFilesDir = context.getExternalFilesDir(null);
        String absolutePath = externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null;
        if (absolutePath != null && externalFilesDir.canRead()) {
            statFs2 = new StatFs(absolutePath);
        }
        return new MemInfoProviderImpl(activityManager, statFs, statFs2);
    }

    /* JADX INFO: renamed from: r */
    private final OsBuildInfoProviderImpl m65856r() {
        return new OsBuildInfoProviderImpl();
    }

    /* JADX INFO: renamed from: s */
    private final PackageManagerDataSourceImpl m65857s(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.m151743i(packageManager, "context.packageManager");
        return new PackageManagerDataSourceImpl(packageManager);
    }

    /* JADX INFO: renamed from: t */
    private final SensorDataSourceImpl m65858t(Context context) {
        Object systemService = context.getSystemService("sensor");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return new SensorDataSourceImpl((SensorManager) systemService);
    }

    /* JADX INFO: renamed from: u */
    private final SettingsDataSourceImpl m65859u(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.m151743i(contentResolver, "context.contentResolver");
        return new SettingsDataSourceImpl(contentResolver);
    }
}
