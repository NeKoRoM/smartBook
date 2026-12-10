package com.russhwolf.settings.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.russhwolf.settings.ExperimentalSettingsApi;
import com.russhwolf.settings.ObservableSettings;
import com.russhwolf.settings.SettingsListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes5.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001*J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ-\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ-\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ-\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b \u0010\u001cJ-\u0010!\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b!\u0010\u001cR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/BlockingObservableSettings;", "Lcom/russhwolf/settings/coroutines/BlockingSuspendSettings;", "Lcom/russhwolf/settings/ObservableSettings;", "", C14170v8.h.f104159W, "", "defaultValue", "Lkotlin/Function1;", "", "callback", "Lcom/russhwolf/settings/SettingsListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "j", "(Ljava/lang/String;FLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "t", "(Ljava/lang/String;DLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "r", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", TtmlNode.TAG_P, C13832nb.f102296q, "s", "h", "u", "Lcom/russhwolf/settings/coroutines/FlowSettings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/russhwolf/settings/coroutines/FlowSettings;", "delegate", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Listener", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class BlockingObservableSettings extends BlockingSuspendSettings implements ObservableSettings {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FlowSettings delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/BlockingObservableSettings$Listener;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/russhwolf/settings/SettingsListener;", "Lkotlinx/coroutines/flow/Flow;", "flow", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function1;", "", "callback", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;)V", "deactivate", "()V", "Lkotlinx/coroutines/Job;", "a", "Lkotlinx/coroutines/Job;", "job", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Listener<T> implements SettingsListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Job job;

        public Listener(Flow flow, CoroutineScope scope, Function1 callback) {
            Intrinsics.m151744j(flow, "flow");
            Intrinsics.m151744j(scope, "scope");
            Intrinsics.m151744j(callback, "callback");
            this.job = FlowKt.m159080L(FlowKt.m159085Q(FlowKt.m159120u(flow, 1), new BlockingObservableSettings$Listener$job$1(callback, null)), scope);
        }

        @Override // com.russhwolf.settings.SettingsListener
        public void deactivate() {
            Job.DefaultImpls.m158513a(this.job, null, 1, null);
        }
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: d */
    public SettingsListener mo119376d(String key, int defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119435I(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: h */
    public SettingsListener mo119377h(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119432F(key), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: i */
    public SettingsListener mo119378i(String key, String defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119436f(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: j */
    public SettingsListener mo119379j(String key, float defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119438l(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: k */
    public SettingsListener mo119380k(String key, long defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119437h(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: n */
    public SettingsListener mo119381n(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119441u(key), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: p */
    public SettingsListener mo119382p(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119439r(key), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: q */
    public SettingsListener mo119383q(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119431A(key), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: r */
    public SettingsListener mo119384r(String key, boolean defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119440s(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: s */
    public SettingsListener mo119385s(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119442v(key), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: t */
    public SettingsListener mo119386t(String key, double defaultValue, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119433G(key, defaultValue), this.scope, callback);
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: u */
    public SettingsListener mo119387u(String key, Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return new Listener(this.delegate.mo119434H(key), this.scope, callback);
    }
}
