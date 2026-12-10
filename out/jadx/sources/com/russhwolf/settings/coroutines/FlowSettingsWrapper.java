package com.russhwolf.settings.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.russhwolf.settings.ExperimentalSettingsApi;
import com.russhwolf.settings.ObservableSettings;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ \u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b!\u0010\"J \u0010#\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\fH\u0096@¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b%\u0010\"J \u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b(\u0010\"J \u0010)\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b+\u0010\"J \u0010,\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b.\u0010\"J \u0010/\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b1\u0010\"R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00107¨\u00069"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/FlowSettingsWrapper;", "Lcom/russhwolf/settings/coroutines/SuspendSettingsWrapper;", "Lcom/russhwolf/settings/coroutines/FlowSettings;", "", C14170v8.h.f104159W, "", "defaultValue", "Lkotlinx/coroutines/flow/Flow;", "I", "(Ljava/lang/String;I)Lkotlinx/coroutines/flow/Flow;", "A", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", "h", "(Ljava/lang/String;J)Lkotlinx/coroutines/flow/Flow;", "r", "f", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "u", "", "l", "(Ljava/lang/String;F)Lkotlinx/coroutines/flow/Flow;", "v", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;D)Lkotlinx/coroutines/flow/Flow;", "F", "", "s", "(Ljava/lang/String;Z)Lkotlinx/coroutines/flow/Flow;", "H", "m", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "i", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "e", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "g", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Lcom/russhwolf/settings/ObservableSettings;", "c", "Lcom/russhwolf/settings/ObservableSettings;", "delegate", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class FlowSettingsWrapper extends SuspendSettingsWrapper implements FlowSettings {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ObservableSettings delegate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineDispatcher dispatcher;

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: A */
    public Flow mo119431A(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119412h(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: B */
    public Object mo119443B(String str, Continuation continuation) {
        return super.mo119443B(str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: F */
    public Flow mo119432F(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119408d(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: G */
    public Flow mo119433G(String key, double defaultValue) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119407c(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: H */
    public Flow mo119434H(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119406b(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: I */
    public Flow mo119435I(String key, int defaultValue) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119411g(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: d */
    public Object mo119444d(String str, Continuation continuation) {
        return super.mo119444d(str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: e */
    public Object mo119445e(String str, double d3, Continuation continuation) {
        return super.mo119445e(str, d3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: f */
    public Flow mo119436f(String key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119415k(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: g */
    public Object mo119446g(String str, boolean z2, Continuation continuation) {
        return super.mo119446g(str, z2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: h */
    public Flow mo119437h(String key, long defaultValue) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119413i(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: i */
    public Object mo119447i(String str, float f3, Continuation continuation) {
        return super.mo119447i(str, f3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: l */
    public Flow mo119438l(String key, float defaultValue) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119409e(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: m */
    public Object mo119448m(String str, int i3, Continuation continuation) {
        return super.mo119448m(str, i3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: p */
    public Object mo119449p(String str, String str2, Continuation continuation) {
        return super.mo119449p(str, str2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: q */
    public Object mo119450q(String str, Continuation continuation) {
        return super.mo119450q(str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: r */
    public Flow mo119439r(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119414j(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: s */
    public Flow mo119440s(String key, boolean defaultValue) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119405a(this.delegate, key, defaultValue), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: t */
    public Object mo119451t(String str, Continuation continuation) {
        return super.mo119451t(str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: u */
    public Flow mo119441u(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119416l(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.FlowSettings
    /* JADX INFO: renamed from: v */
    public Flow mo119442v(String key) {
        Intrinsics.m151744j(key, "key");
        return FlowKt.m159077I(CoroutineExtensionsKt.m119410f(this.delegate, key), this.dispatcher);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: w */
    public Object mo119452w(String str, long j3, Continuation continuation) {
        return super.mo119452w(str, j3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: x */
    public Object mo119453x(String str, Continuation continuation) {
        return super.mo119453x(str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettingsWrapper, com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: y */
    public Object mo119454y(String str, Continuation continuation) {
        return super.mo119454y(str, continuation);
    }
}
