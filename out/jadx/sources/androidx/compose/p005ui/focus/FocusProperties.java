package androidx.compose.p005ui.focus;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR$\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR$\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR$\u0010 \u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR$\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rRB\u0010,\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$8W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b*\u0010+\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)RB\u00100\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$8W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "", "", "i", "()Z", "e", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/FocusRequester;", "<anonymous parameter 0>", "a", "()Landroidx/compose/ui/focus/FocusRequester;", "setNext", "(Landroidx/compose/ui/focus/FocusRequester;)V", "next", "f", "setPrevious", "previous", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setUp", "up", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setDown", "down", "getLeft", "setLeft", TtmlNode.LEFT, "getRight", "setRight", TtmlNode.RIGHT, "getStart", "setStart", "start", "getEnd", "setEnd", TtmlNode.END, "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "h", "()Lkotlin/jvm/functions/Function1;", "j", "(Lkotlin/jvm/functions/Function1;)V", "getEnter$annotations", "()V", "enter", "c", "g", "getExit$annotations", "exit", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface FocusProperties {

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusProperties$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    public abstract /* synthetic */ class CC {
        /* JADX INFO: renamed from: a */
        public static FocusRequester m17281a(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: b */
        public static FocusRequester m17282b(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: c */
        public static Function1 m17283c(FocusProperties focusProperties) {
            return new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusProperties$enter$1
                /* JADX INFO: renamed from: b */
                public final FocusRequester m17293b(int i3) {
                    return FocusRequester.INSTANCE.m17309b();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m17293b(((FocusDirection) obj).getValue());
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public static Function1 m17284d(FocusProperties focusProperties) {
            return new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusProperties$exit$1
                /* JADX INFO: renamed from: b */
                public final FocusRequester m17294b(int i3) {
                    return FocusRequester.INSTANCE.m17309b();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m17294b(((FocusDirection) obj).getValue());
                }
            };
        }

        /* JADX INFO: renamed from: e */
        public static FocusRequester m17285e(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: f */
        public static FocusRequester m17286f(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: g */
        public static FocusRequester m17287g(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: h */
        public static FocusRequester m17288h(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: i */
        public static FocusRequester m17289i(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: j */
        public static FocusRequester m17290j(FocusProperties focusProperties) {
            return FocusRequester.INSTANCE.m17309b();
        }

        /* JADX INFO: renamed from: k */
        public static void m17291k(FocusProperties focusProperties, Function1 function1) {
        }

        /* JADX INFO: renamed from: l */
        public static void m17292l(FocusProperties focusProperties, Function1 function1) {
        }
    }

    /* JADX INFO: renamed from: a */
    FocusRequester mo17271a();

    /* JADX INFO: renamed from: b */
    FocusRequester mo17272b();

    /* JADX INFO: renamed from: c */
    Function1 mo17273c();

    /* JADX INFO: renamed from: d */
    FocusRequester mo17274d();

    /* JADX INFO: renamed from: e */
    void mo17275e(boolean z2);

    /* JADX INFO: renamed from: f */
    FocusRequester mo17276f();

    /* JADX INFO: renamed from: g */
    void mo17277g(Function1 function1);

    FocusRequester getEnd();

    FocusRequester getLeft();

    FocusRequester getRight();

    FocusRequester getStart();

    /* JADX INFO: renamed from: h */
    Function1 mo17278h();

    /* JADX INFO: renamed from: i */
    boolean mo17279i();

    /* JADX INFO: renamed from: j */
    void mo17280j(Function1 function1);
}
