package gatewayprotocol.p375v1;

import com.google.protobuf.kotlin.ProtoDslMarker;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"Lgatewayprotocol/v1/InitializationDeviceInfoKt;", "", "()V", "Dsl", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class InitializationDeviceInfoKt {

    @NotNull
    public static final InitializationDeviceInfoKt INSTANCE = new InitializationDeviceInfoKt();

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001WB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010B\u001a\u00020CH\u0001J\u0006\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u00020EJ\u0006\u0010G\u001a\u00020EJ\u0006\u0010H\u001a\u00020EJ\u0006\u0010I\u001a\u00020EJ\u0006\u0010J\u001a\u00020EJ\u0006\u0010K\u001a\u00020EJ\u0006\u0010L\u001a\u00020EJ\u0006\u0010M\u001a\u00020EJ\u0006\u0010N\u001a\u00020EJ\u0006\u0010O\u001a\u00020EJ\u0006\u0010P\u001a\u00020EJ\u0006\u0010Q\u001a\u00020EJ\u0006\u0010R\u001a\u00020EJ\u0006\u0010S\u001a\u00020EJ\u0006\u0010T\u001a\u00020EJ\u0006\u0010U\u001a\u00020VR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R$\u0010$\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R$\u0010'\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R$\u0010*\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R$\u0010-\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R$\u00100\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R$\u00103\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017R$\u00106\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 R$\u00109\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u0010 R$\u0010<\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010\u001e\"\u0004\b>\u0010 R$\u0010?\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\u000f\"\u0004\bA\u0010\u0011¨\u0006X"}, m150671d2 = {"Lgatewayprotocol/v1/InitializationDeviceInfoKt$Dsl;", "", "_builder", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationDeviceInfo$Builder;", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationDeviceInfo$Builder;)V", "value", "", C14170v8.i.f104239Y, "getBatteryLevel", "()D", "setBatteryLevel", "(D)V", "", "batteryStatus", "getBatteryStatus", "()I", "setBatteryStatus", "(I)V", "", "bundleId", "getBundleId", "()Ljava/lang/String;", "setBundleId", "(Ljava/lang/String;)V", C14170v8.i.f104277t, "getConnectionType", "setConnectionType", "", "currentUiTheme", "getCurrentUiTheme", "()J", "setCurrentUiTheme", "(J)V", "deviceMake", "getDeviceMake", "setDeviceMake", C14170v8.i.f104262l, "getDeviceModel", "setDeviceModel", "hashedDeviceName", "getHashedDeviceName", "setHashedDeviceName", "language", "getLanguage", "setLanguage", "localList", "getLocalList", "setLocalList", "networkOperator", "getNetworkOperator", "setNetworkOperator", "osVersion", "getOsVersion", "setOsVersion", "systemBootTime", "getSystemBootTime", "setSystemBootTime", "totalDiskSpace", "getTotalDiskSpace", "setTotalDiskSpace", "totalRamMemory", "getTotalRamMemory", "setTotalRamMemory", "trackingAuthStatus", "getTrackingAuthStatus", "setTrackingAuthStatus", "_build", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationDeviceInfo;", "clearBatteryLevel", "", "clearBatteryStatus", "clearBundleId", "clearConnectionType", "clearCurrentUiTheme", "clearDeviceMake", "clearDeviceModel", "clearHashedDeviceName", "clearLanguage", "clearLocalList", "clearNetworkOperator", "clearOsVersion", "clearSystemBootTime", "clearTotalDiskSpace", "clearTotalRamMemory", "clearTrackingAuthStatus", "hasTrackingAuthStatus", "", "Companion", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final InitializationRequestOuterClass.InitializationDeviceInfo.Builder _builder;

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, m150671d2 = {"Lgatewayprotocol/v1/InitializationDeviceInfoKt$Dsl$Companion;", "", "()V", "_create", "Lgatewayprotocol/v1/InitializationDeviceInfoKt$Dsl;", "builder", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationDeviceInfo$Builder;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.InitializationDeviceInfo.Builder builder) {
                Intrinsics.m151744j(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        private Dsl(InitializationRequestOuterClass.InitializationDeviceInfo.Builder builder) {
            this._builder = builder;
        }

        public /* synthetic */ Dsl(InitializationRequestOuterClass.InitializationDeviceInfo.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        @PublishedApi
        public final /* synthetic */ InitializationRequestOuterClass.InitializationDeviceInfo _build() {
            InitializationRequestOuterClass.InitializationDeviceInfo initializationDeviceInfoBuild = this._builder.build();
            Intrinsics.m151743i(initializationDeviceInfoBuild, "_builder.build()");
            return initializationDeviceInfoBuild;
        }

        public final void clearBatteryLevel() {
            this._builder.clearBatteryLevel();
        }

        public final void clearBatteryStatus() {
            this._builder.clearBatteryStatus();
        }

        public final void clearBundleId() {
            this._builder.clearBundleId();
        }

        public final void clearConnectionType() {
            this._builder.clearConnectionType();
        }

        public final void clearCurrentUiTheme() {
            this._builder.clearCurrentUiTheme();
        }

        public final void clearDeviceMake() {
            this._builder.clearDeviceMake();
        }

        public final void clearDeviceModel() {
            this._builder.clearDeviceModel();
        }

        public final void clearHashedDeviceName() {
            this._builder.clearHashedDeviceName();
        }

        public final void clearLanguage() {
            this._builder.clearLanguage();
        }

        public final void clearLocalList() {
            this._builder.clearLocalList();
        }

        public final void clearNetworkOperator() {
            this._builder.clearNetworkOperator();
        }

        public final void clearOsVersion() {
            this._builder.clearOsVersion();
        }

        public final void clearSystemBootTime() {
            this._builder.clearSystemBootTime();
        }

        public final void clearTotalDiskSpace() {
            this._builder.clearTotalDiskSpace();
        }

        public final void clearTotalRamMemory() {
            this._builder.clearTotalRamMemory();
        }

        public final void clearTrackingAuthStatus() {
            this._builder.clearTrackingAuthStatus();
        }

        @JvmName
        public final double getBatteryLevel() {
            return this._builder.getBatteryLevel();
        }

        @JvmName
        public final int getBatteryStatus() {
            return this._builder.getBatteryStatus();
        }

        @JvmName
        @NotNull
        public final String getBundleId() {
            String bundleId = this._builder.getBundleId();
            Intrinsics.m151743i(bundleId, "_builder.getBundleId()");
            return bundleId;
        }

        @JvmName
        @NotNull
        public final String getConnectionType() {
            String connectionType = this._builder.getConnectionType();
            Intrinsics.m151743i(connectionType, "_builder.getConnectionType()");
            return connectionType;
        }

        @JvmName
        public final long getCurrentUiTheme() {
            return this._builder.getCurrentUiTheme();
        }

        @JvmName
        @NotNull
        public final String getDeviceMake() {
            String deviceMake = this._builder.getDeviceMake();
            Intrinsics.m151743i(deviceMake, "_builder.getDeviceMake()");
            return deviceMake;
        }

        @JvmName
        @NotNull
        public final String getDeviceModel() {
            String deviceModel = this._builder.getDeviceModel();
            Intrinsics.m151743i(deviceModel, "_builder.getDeviceModel()");
            return deviceModel;
        }

        @JvmName
        @NotNull
        public final String getHashedDeviceName() {
            String hashedDeviceName = this._builder.getHashedDeviceName();
            Intrinsics.m151743i(hashedDeviceName, "_builder.getHashedDeviceName()");
            return hashedDeviceName;
        }

        @JvmName
        @NotNull
        public final String getLanguage() {
            String language = this._builder.getLanguage();
            Intrinsics.m151743i(language, "_builder.getLanguage()");
            return language;
        }

        @JvmName
        @NotNull
        public final String getLocalList() {
            String localList = this._builder.getLocalList();
            Intrinsics.m151743i(localList, "_builder.getLocalList()");
            return localList;
        }

        @JvmName
        @NotNull
        public final String getNetworkOperator() {
            String networkOperator = this._builder.getNetworkOperator();
            Intrinsics.m151743i(networkOperator, "_builder.getNetworkOperator()");
            return networkOperator;
        }

        @JvmName
        @NotNull
        public final String getOsVersion() {
            String osVersion = this._builder.getOsVersion();
            Intrinsics.m151743i(osVersion, "_builder.getOsVersion()");
            return osVersion;
        }

        @JvmName
        public final long getSystemBootTime() {
            return this._builder.getSystemBootTime();
        }

        @JvmName
        public final long getTotalDiskSpace() {
            return this._builder.getTotalDiskSpace();
        }

        @JvmName
        public final long getTotalRamMemory() {
            return this._builder.getTotalRamMemory();
        }

        @JvmName
        public final int getTrackingAuthStatus() {
            return this._builder.getTrackingAuthStatus();
        }

        public final boolean hasTrackingAuthStatus() {
            return this._builder.hasTrackingAuthStatus();
        }

        @JvmName
        public final void setBatteryLevel(double d3) {
            this._builder.setBatteryLevel(d3);
        }

        @JvmName
        public final void setBatteryStatus(int i3) {
            this._builder.setBatteryStatus(i3);
        }

        @JvmName
        public final void setBundleId(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setBundleId(value);
        }

        @JvmName
        public final void setConnectionType(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setConnectionType(value);
        }

        @JvmName
        public final void setCurrentUiTheme(long j3) {
            this._builder.setCurrentUiTheme(j3);
        }

        @JvmName
        public final void setDeviceMake(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setDeviceMake(value);
        }

        @JvmName
        public final void setDeviceModel(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setDeviceModel(value);
        }

        @JvmName
        public final void setHashedDeviceName(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setHashedDeviceName(value);
        }

        @JvmName
        public final void setLanguage(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setLanguage(value);
        }

        @JvmName
        public final void setLocalList(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setLocalList(value);
        }

        @JvmName
        public final void setNetworkOperator(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setNetworkOperator(value);
        }

        @JvmName
        public final void setOsVersion(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this._builder.setOsVersion(value);
        }

        @JvmName
        public final void setSystemBootTime(long j3) {
            this._builder.setSystemBootTime(j3);
        }

        @JvmName
        public final void setTotalDiskSpace(long j3) {
            this._builder.setTotalDiskSpace(j3);
        }

        @JvmName
        public final void setTotalRamMemory(long j3) {
            this._builder.setTotalRamMemory(j3);
        }

        @JvmName
        public final void setTrackingAuthStatus(int i3) {
            this._builder.setTrackingAuthStatus(i3);
        }
    }

    private InitializationDeviceInfoKt() {
    }
}
