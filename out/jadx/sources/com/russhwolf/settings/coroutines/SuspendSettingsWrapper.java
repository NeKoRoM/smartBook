package com.russhwolf.settings.coroutines;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.russhwolf.settings.ExperimentalSettingsApi;
import com.russhwolf.settings.Settings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes13.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\u0005J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0011J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0014\u0010\fJ \u0010\u0016\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0019\u0010\fJ \u0010\u001a\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u001c\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u001d\u0010\fJ \u0010\u001f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b!\u0010 J\u001a\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\"\u0010\fJ \u0010$\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020#H\u0096@¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020#H\u0096@¢\u0006\u0004\b&\u0010%J\u001a\u0010'\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b'\u0010\fJ \u0010(\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH\u0096@¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0004\b*\u0010)J\u001a\u0010+\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b+\u0010\fR\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100¨\u00062"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/SuspendSettingsWrapper;", "Lcom/russhwolf/settings/coroutines/SuspendSettings;", "", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", C14170v8.h.f104159W, "D", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "value", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultValue", "m", "y", "", "z", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "E", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "B", "", "c", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "x", "", "C", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "t", "Lcom/russhwolf/settings/Settings;", "Lcom/russhwolf/settings/Settings;", "delegate", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
class SuspendSettingsWrapper implements SuspendSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Settings delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: K */
    static /* synthetic */ Object m119467K(SuspendSettingsWrapper suspendSettingsWrapper, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$clear$2(suspendSettingsWrapper, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: L */
    static /* synthetic */ Object m119468L(SuspendSettingsWrapper suspendSettingsWrapper, String str, boolean z2, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getBoolean$2(suspendSettingsWrapper, str, z2, null), continuation);
    }

    /* JADX INFO: renamed from: M */
    static /* synthetic */ Object m119469M(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getBooleanOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: N */
    static /* synthetic */ Object m119470N(SuspendSettingsWrapper suspendSettingsWrapper, String str, double d3, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getDouble$2(suspendSettingsWrapper, str, d3, null), continuation);
    }

    /* JADX INFO: renamed from: O */
    static /* synthetic */ Object m119471O(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getDoubleOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: P */
    static /* synthetic */ Object m119472P(SuspendSettingsWrapper suspendSettingsWrapper, String str, float f3, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getFloat$2(suspendSettingsWrapper, str, f3, null), continuation);
    }

    /* JADX INFO: renamed from: Q */
    static /* synthetic */ Object m119473Q(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getFloatOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: R */
    static /* synthetic */ Object m119474R(SuspendSettingsWrapper suspendSettingsWrapper, String str, int i3, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getInt$2(suspendSettingsWrapper, str, i3, null), continuation);
    }

    /* JADX INFO: renamed from: S */
    static /* synthetic */ Object m119475S(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getIntOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: T */
    static /* synthetic */ Object m119476T(SuspendSettingsWrapper suspendSettingsWrapper, String str, long j3, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getLong$2(suspendSettingsWrapper, str, j3, null), continuation);
    }

    /* JADX INFO: renamed from: U */
    static /* synthetic */ Object m119477U(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getLongOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: V */
    static /* synthetic */ Object m119478V(SuspendSettingsWrapper suspendSettingsWrapper, String str, String str2, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getString$2(suspendSettingsWrapper, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: W */
    static /* synthetic */ Object m119479W(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$getStringOrNull$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: X */
    static /* synthetic */ Object m119480X(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$hasKey$2(suspendSettingsWrapper, str, null), continuation);
    }

    /* JADX INFO: renamed from: Y */
    static /* synthetic */ Object m119481Y(SuspendSettingsWrapper suspendSettingsWrapper, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$keys$2(suspendSettingsWrapper, null), continuation);
    }

    /* JADX INFO: renamed from: Z */
    static /* synthetic */ Object m119482Z(SuspendSettingsWrapper suspendSettingsWrapper, String str, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putBoolean$2(suspendSettingsWrapper, str, z2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: a0 */
    static /* synthetic */ Object m119483a0(SuspendSettingsWrapper suspendSettingsWrapper, String str, double d3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putDouble$2(suspendSettingsWrapper, str, d3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b0 */
    static /* synthetic */ Object m119484b0(SuspendSettingsWrapper suspendSettingsWrapper, String str, float f3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putFloat$2(suspendSettingsWrapper, str, f3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c0 */
    static /* synthetic */ Object m119485c0(SuspendSettingsWrapper suspendSettingsWrapper, String str, int i3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putInt$2(suspendSettingsWrapper, str, i3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d0 */
    static /* synthetic */ Object m119486d0(SuspendSettingsWrapper suspendSettingsWrapper, String str, long j3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putLong$2(suspendSettingsWrapper, str, j3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: e0 */
    static /* synthetic */ Object m119487e0(SuspendSettingsWrapper suspendSettingsWrapper, String str, String str2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$putString$2(suspendSettingsWrapper, str, str2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f0 */
    static /* synthetic */ Object m119488f0(SuspendSettingsWrapper suspendSettingsWrapper, String str, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$remove$2(suspendSettingsWrapper, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: g0 */
    static /* synthetic */ Object m119489g0(SuspendSettingsWrapper suspendSettingsWrapper, Continuation continuation) {
        return BuildersKt.m158288g(suspendSettingsWrapper.dispatcher, new SuspendSettingsWrapper$size$2(suspendSettingsWrapper, null), continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: B */
    public Object mo119443B(String str, Continuation continuation) {
        return m119479W(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: C */
    public Object mo119455C(String str, double d3, Continuation continuation) {
        return m119483a0(this, str, d3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: D */
    public Object mo119456D(String str, Continuation continuation) {
        return m119488f0(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: E */
    public Object mo119457E(String str, String str2, Continuation continuation) {
        return m119487e0(this, str, str2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: a */
    public Object mo119458a(Continuation continuation) {
        return m119467K(this, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: b */
    public Object mo119459b(Continuation continuation) {
        return m119489g0(this, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: c */
    public Object mo119460c(String str, float f3, Continuation continuation) {
        return m119484b0(this, str, f3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: d */
    public Object mo119444d(String str, Continuation continuation) {
        return m119477U(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: e */
    public Object mo119445e(String str, double d3, Continuation continuation) {
        return m119470N(this, str, d3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: g */
    public Object mo119446g(String str, boolean z2, Continuation continuation) {
        return m119468L(this, str, z2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: i */
    public Object mo119447i(String str, float f3, Continuation continuation) {
        return m119472P(this, str, f3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: j */
    public Object mo119461j(String str, Continuation continuation) {
        return m119480X(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: k */
    public Object mo119462k(String str, int i3, Continuation continuation) {
        return m119485c0(this, str, i3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: m */
    public Object mo119448m(String str, int i3, Continuation continuation) {
        return m119474R(this, str, i3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: n */
    public Object mo119463n(String str, boolean z2, Continuation continuation) {
        return m119482Z(this, str, z2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: o */
    public Object mo119464o(Continuation continuation) {
        return m119481Y(this, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: p */
    public Object mo119449p(String str, String str2, Continuation continuation) {
        return m119478V(this, str, str2, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: q */
    public Object mo119450q(String str, Continuation continuation) {
        return m119471O(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: t */
    public Object mo119451t(String str, Continuation continuation) {
        return m119469M(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: w */
    public Object mo119452w(String str, long j3, Continuation continuation) {
        return m119476T(this, str, j3, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: x */
    public Object mo119453x(String str, Continuation continuation) {
        return m119473Q(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: y */
    public Object mo119454y(String str, Continuation continuation) {
        return m119475S(this, str, continuation);
    }

    @Override // com.russhwolf.settings.coroutines.SuspendSettings
    /* JADX INFO: renamed from: z */
    public Object mo119465z(String str, long j3, Continuation continuation) {
        return m119486d0(this, str, j3, continuation);
    }
}
