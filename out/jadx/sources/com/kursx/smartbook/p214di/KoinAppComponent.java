package com.kursx.smartbook.p214di;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\r\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/di/KoinAppComponent;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Lcom/kursx/smartbook/colors/ColorPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "a", "()Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "Lcom/kursx/smartbook/prefs/Preferences;", "c", "()Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/RemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/CommonRouter;", "f", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KoinAppComponent implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy colorPreferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy preferences;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX WARN: Multi-variable type inference failed */
    public KoinAppComponent() {
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.colorPreferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<ColorPreferences>() { // from class: com.kursx.smartbook.di.KoinAppComponent$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(ColorPreferences.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b2 = koinPlatformTools.m165216b();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<Preferences>() { // from class: com.kursx.smartbook.di.KoinAppComponent$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Preferences.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b3 = koinPlatformTools.m165216b();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.remoteConfig = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<RemoteConfig>() { // from class: com.kursx.smartbook.di.KoinAppComponent$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RemoteConfig.class), objArr4, objArr5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b4 = koinPlatformTools.m165216b();
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.di.KoinAppComponent$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(CommonRouter.class), objArr6, objArr7);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final ColorPreferences m101788a() {
        return (ColorPreferences) this.colorPreferences.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final CommonRouter m101789b() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Preferences m101790c() {
        return (Preferences) this.preferences.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final RemoteConfig m101791d() {
        return (RemoteConfig) this.remoteConfig.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
