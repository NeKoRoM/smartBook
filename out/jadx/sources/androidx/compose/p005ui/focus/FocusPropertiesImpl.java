package androidx.compose.p005ui.focus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u0019\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\"\u0010\u001b\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\"\u0010\u001e\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\"\u0010\"\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\"\u0010&\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u0011R\"\u0010)\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u0011R4\u00101\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\f0*8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0003\u001a\u0004\b#\u0010.\"\u0004\b,\u0010/R4\u00104\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\f0*8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b2\u0010-\u0012\u0004\b3\u0010\u0003\u001a\u0004\b\u0013\u0010.\"\u0004\b\u001f\u0010/¨\u00065"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusPropertiesImpl;", "Landroidx/compose/ui/focus/FocusProperties;", "<init>", "()V", "", "a", "Z", "i", "()Z", "e", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/FocusRequester;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/focus/FocusRequester;", "()Landroidx/compose/ui/focus/FocusRequester;", "setNext", "(Landroidx/compose/ui/focus/FocusRequester;)V", "next", "c", "f", "setPrevious", "previous", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setUp", "up", "setDown", "down", "getLeft", "setLeft", TtmlNode.LEFT, "g", "getRight", "setRight", TtmlNode.RIGHT, "h", "getStart", "setStart", "start", "getEnd", "setEnd", TtmlNode.END, "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "j", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "getEnter$annotations", "enter", CampaignEx.JSON_KEY_AD_K, "getExit$annotations", "exit", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusPropertiesImpl implements FocusProperties {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean canFocus = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private FocusRequester next;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private FocusRequester previous;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private FocusRequester up;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private FocusRequester down;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private FocusRequester left;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private FocusRequester right;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private FocusRequester start;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private FocusRequester end;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Function1 enter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Function1 exit;

    public FocusPropertiesImpl() {
        FocusRequester.Companion companion = FocusRequester.INSTANCE;
        this.next = companion.m17309b();
        this.previous = companion.m17309b();
        this.up = companion.m17309b();
        this.down = companion.m17309b();
        this.left = companion.m17309b();
        this.right = companion.m17309b();
        this.start = companion.m17309b();
        this.end = companion.m17309b();
        this.enter = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$enter$1
            /* JADX INFO: renamed from: b */
            public final FocusRequester m17297b(int i3) {
                return FocusRequester.INSTANCE.m17309b();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m17297b(((FocusDirection) obj).getValue());
            }
        };
        this.exit = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$exit$1
            /* JADX INFO: renamed from: b */
            public final FocusRequester m17298b(int i3) {
                return FocusRequester.INSTANCE.m17309b();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m17298b(((FocusDirection) obj).getValue());
            }
        };
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: a, reason: from getter */
    public FocusRequester getNext() {
        return this.next;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: b, reason: from getter */
    public FocusRequester getUp() {
        return this.up;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: c, reason: from getter */
    public Function1 getExit() {
        return this.exit;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: d, reason: from getter */
    public FocusRequester getDown() {
        return this.down;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: e */
    public void mo17275e(boolean z2) {
        this.canFocus = z2;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: f, reason: from getter */
    public FocusRequester getPrevious() {
        return this.previous;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: g */
    public void mo17277g(Function1 function1) {
        this.exit = function1;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public FocusRequester getEnd() {
        return this.end;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public FocusRequester getLeft() {
        return this.left;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public FocusRequester getRight() {
        return this.right;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    public FocusRequester getStart() {
        return this.start;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: h, reason: from getter */
    public Function1 getEnter() {
        return this.enter;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getCanFocus() {
        return this.canFocus;
    }

    @Override // androidx.compose.p005ui.focus.FocusProperties
    /* JADX INFO: renamed from: j */
    public void mo17280j(Function1 function1) {
        this.enter = function1;
    }
}
