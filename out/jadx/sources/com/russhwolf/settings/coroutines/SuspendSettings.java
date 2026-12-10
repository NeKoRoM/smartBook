package com.russhwolf.settings.coroutines;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.russhwolf.settings.ExperimentalSettingsApi;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes11.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\bg\u0018\u00002\u00020\u0001:\u0001,J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\u0005J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0013\u0010\u0011J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0014\u0010\fJ \u0010\u0016\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0019\u0010\fJ \u0010\u001a\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u001c\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u001d\u0010\fJ \u0010\u001f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u001eH¦@¢\u0006\u0004\b\u001f\u0010 J \u0010!\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u001eH¦@¢\u0006\u0004\b!\u0010 J\u001a\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b\"\u0010\fJ \u0010$\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020#H¦@¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020#H¦@¢\u0006\u0004\b&\u0010%J\u001a\u0010'\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b'\u0010\fJ \u0010(\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH¦@¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH¦@¢\u0006\u0004\b*\u0010)J\u001a\u0010+\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0004\b+\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/SuspendSettings;", "", "", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", C14170v8.h.f104159W, "D", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "value", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultValue", "m", "y", "", "z", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "E", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "B", "", "c", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "x", "", "C", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "t", "Companion", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface SuspendSettings {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/SuspendSettings$Companion;", "", "()V", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f130826a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: B */
    Object mo119443B(String str, Continuation continuation);

    /* JADX INFO: renamed from: C */
    Object mo119455C(String str, double d3, Continuation continuation);

    /* JADX INFO: renamed from: D */
    Object mo119456D(String str, Continuation continuation);

    /* JADX INFO: renamed from: E */
    Object mo119457E(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: a */
    Object mo119458a(Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo119459b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo119460c(String str, float f3, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo119444d(String str, Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo119445e(String str, double d3, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo119446g(String str, boolean z2, Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo119447i(String str, float f3, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo119461j(String str, Continuation continuation);

    /* JADX INFO: renamed from: k */
    Object mo119462k(String str, int i3, Continuation continuation);

    /* JADX INFO: renamed from: m */
    Object mo119448m(String str, int i3, Continuation continuation);

    /* JADX INFO: renamed from: n */
    Object mo119463n(String str, boolean z2, Continuation continuation);

    /* JADX INFO: renamed from: o */
    Object mo119464o(Continuation continuation);

    /* JADX INFO: renamed from: p */
    Object mo119449p(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: q */
    Object mo119450q(String str, Continuation continuation);

    /* JADX INFO: renamed from: t */
    Object mo119451t(String str, Continuation continuation);

    /* JADX INFO: renamed from: w */
    Object mo119452w(String str, long j3, Continuation continuation);

    /* JADX INFO: renamed from: x */
    Object mo119453x(String str, Continuation continuation);

    /* JADX INFO: renamed from: y */
    Object mo119454y(String str, Continuation continuation);

    /* JADX INFO: renamed from: z */
    Object mo119465z(String str, long j3, Continuation continuation);
}
