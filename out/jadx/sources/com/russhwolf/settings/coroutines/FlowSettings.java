package com.russhwolf.settings.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.russhwolf.settings.ExperimentalSettingsApi;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes5.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u001eJ%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\nJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\nJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\nJ%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\nJ%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/FlowSettings;", "Lcom/russhwolf/settings/coroutines/SuspendSettings;", "", C14170v8.h.f104159W, "", "defaultValue", "Lkotlinx/coroutines/flow/Flow;", "I", "(Ljava/lang/String;I)Lkotlinx/coroutines/flow/Flow;", "A", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", "h", "(Ljava/lang/String;J)Lkotlinx/coroutines/flow/Flow;", "r", "f", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "u", "", "l", "(Ljava/lang/String;F)Lkotlinx/coroutines/flow/Flow;", "v", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;D)Lkotlinx/coroutines/flow/Flow;", "F", "", "s", "(Ljava/lang/String;Z)Lkotlinx/coroutines/flow/Flow;", "H", "Companion", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface FlowSettings extends SuspendSettings {

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/FlowSettings$Companion;", "", "()V", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f130823a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: A */
    Flow mo119431A(String key);

    /* JADX INFO: renamed from: F */
    Flow mo119432F(String key);

    /* JADX INFO: renamed from: G */
    Flow mo119433G(String key, double defaultValue);

    /* JADX INFO: renamed from: H */
    Flow mo119434H(String key);

    /* JADX INFO: renamed from: I */
    Flow mo119435I(String key, int defaultValue);

    /* JADX INFO: renamed from: f */
    Flow mo119436f(String key, String defaultValue);

    /* JADX INFO: renamed from: h */
    Flow mo119437h(String key, long defaultValue);

    /* JADX INFO: renamed from: l */
    Flow mo119438l(String key, float defaultValue);

    /* JADX INFO: renamed from: r */
    Flow mo119439r(String key);

    /* JADX INFO: renamed from: s */
    Flow mo119440s(String key, boolean defaultValue);

    /* JADX INFO: renamed from: u */
    Flow mo119441u(String key);

    /* JADX INFO: renamed from: v */
    Flow mo119442v(String key);
}
