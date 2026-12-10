package androidx.compose.p005ui.node;

import androidx.compose.p005ui.focus.FocusProperties;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/node/CanFocusChecker;", "Landroidx/compose/ui/focus/FocusProperties;", "<init>", "()V", "", CampaignEx.JSON_KEY_AD_K, "()Z", "", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Boolean;", "canFocusValue", "value", "i", "e", "(Z)V", "canFocus", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class CanFocusChecker implements FocusProperties {

    /* JADX INFO: renamed from: a */
    public static final CanFocusChecker f28253a = new CanFocusChecker();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Boolean canFocusValue;

    private CanFocusChecker() {
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: a */
    public /* synthetic */ FocusRequester getNext() {
        return FocusProperties.CC.m17286f(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: b */
    public /* synthetic */ FocusRequester getUp() {
        return FocusProperties.CC.m17290j(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Function1 getExit() {
        return FocusProperties.CC.m17284d(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: d */
    public /* synthetic */ FocusRequester getDown() {
        return FocusProperties.CC.m17281a(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: e */
    public void mo17275e(boolean z2) {
        canFocusValue = Boolean.valueOf(z2);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: f */
    public /* synthetic */ FocusRequester getPrevious() {
        return FocusProperties.CC.m17287g(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo17277g(Function1 function1) {
        FocusProperties.CC.m17292l(this, function1);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public /* synthetic */ FocusRequester getEnd() {
        return FocusProperties.CC.m17282b(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public /* synthetic */ FocusRequester getLeft() {
        return FocusProperties.CC.m17285e(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public /* synthetic */ FocusRequester getRight() {
        return FocusProperties.CC.m17288h(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public /* synthetic */ FocusRequester getStart() {
        return FocusProperties.CC.m17289i(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: h */
    public /* synthetic */ Function1 getEnter() {
        return FocusProperties.CC.m17283c(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: i */
    public boolean getCanFocus() {
        Boolean bool = canFocusValue;
        if (bool != null) {
            return bool.booleanValue();
        }
        InlineClassHelperKt.m19570c("canFocus is read before it is written");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo17280j(Function1 function1) {
        FocusProperties.CC.m17291k(this, function1);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m19952k() {
        return canFocusValue != null;
    }

    /* JADX INFO: renamed from: l */
    public final void m19953l() {
        canFocusValue = null;
    }
}
