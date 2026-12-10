package com.unity3d.services.core.properties;

/* JADX INFO: loaded from: classes3.dex */
public class InitializationStatusReader {
    private static final String STATE_INITIALIZED_FAILED = "initialized_failed";
    private static final String STATE_INITIALIZED_SUCCESSFULLY = "initialized_successfully";
    private static final String STATE_INITIALIZING = "initializing";
    private static final String STATE_NOT_INITIALIZED = "not_initialized";

    /* JADX INFO: renamed from: com.unity3d.services.core.properties.InitializationStatusReader$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C188121 {

        /* JADX INFO: renamed from: $SwitchMap$com$unity3d$services$core$properties$SdkProperties$InitializationState */
        static final /* synthetic */ int[] f131530xe3e1bbe9;

        static {
            int[] iArr = new int[SdkProperties.InitializationState.values().length];
            f131530xe3e1bbe9 = iArr;
            try {
                iArr[SdkProperties.InitializationState.NOT_INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131530xe3e1bbe9[SdkProperties.InitializationState.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131530xe3e1bbe9[SdkProperties.InitializationState.INITIALIZED_SUCCESSFULLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f131530xe3e1bbe9[SdkProperties.InitializationState.INITIALIZED_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public String getInitializationStateString(SdkProperties.InitializationState initializationState) {
        int i3 = C188121.f131530xe3e1bbe9[initializationState.ordinal()];
        if (i3 == 1) {
            return "not_initialized";
        }
        if (i3 == 2) {
            return STATE_INITIALIZING;
        }
        if (i3 == 3) {
            return STATE_INITIALIZED_SUCCESSFULLY;
        }
        if (i3 != 4) {
            return null;
        }
        return STATE_INITIALIZED_FAILED;
    }
}
