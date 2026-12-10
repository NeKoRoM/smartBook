package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "", "Landroidx/compose/foundation/text/selection/SelectionLayout;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/text/selection/Selection;", "a", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Landroidx/compose/foundation/text/selection/Selection;", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SelectionAdjustment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11591a;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "m", "()Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "None", "c", CampaignEx.JSON_KEY_AD_K, "Character", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "Word", "e", C13832nb.f102296q, "Paragraph", "f", "l", "CharacterWithWordAccelerate", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f11591a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final SelectionAdjustment None = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: a */
            public final Selection mo8663a(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.m8671h(selectionLayout);
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final SelectionAdjustment Character = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.b
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: a */
            public final Selection mo8663a(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.m8669f(selectionLayout);
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final SelectionAdjustment Word = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.c
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: a */
            public final Selection mo8663a(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.m8673j(selectionLayout);
            }
        };

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final SelectionAdjustment Paragraph = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.d
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: a */
            public final Selection mo8663a(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.m8672i(selectionLayout);
            }
        };

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final SelectionAdjustment CharacterWithWordAccelerate = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.e
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: a */
            public final Selection mo8663a(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.m8670g(selectionLayout);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final Selection m8669f(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.m8686h(None.mo8663a(selectionLayout), selectionLayout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final Selection m8670g(SelectionLayout selectionLayout) {
            Selection.AnchorInfo end;
            Selection.AnchorInfo anchorInfoM8690l;
            Selection.AnchorInfo start;
            Selection.AnchorInfo end2;
            Selection selectionMo8605d = selectionLayout.mo8605d();
            if (selectionMo8605d == null) {
                return Word.mo8663a(selectionLayout);
            }
            if (selectionLayout.mo8602a()) {
                end = selectionMo8605d.getStart();
                anchorInfoM8690l = SelectionAdjustmentKt.m8690l(selectionLayout, selectionLayout.mo8608g(), end);
                end2 = selectionMo8605d.getEnd();
                start = anchorInfoM8690l;
            } else {
                end = selectionMo8605d.getEnd();
                anchorInfoM8690l = SelectionAdjustmentKt.m8690l(selectionLayout, selectionLayout.mo8607f(), end);
                start = selectionMo8605d.getStart();
                end2 = anchorInfoM8690l;
            }
            if (Intrinsics.m151739e(anchorInfoM8690l, end)) {
                return selectionMo8605d;
            }
            return SelectionAdjustmentKt.m8686h(new Selection(start, end2, selectionLayout.mo8604c() == CrossStatus.CROSSED || (selectionLayout.mo8604c() == CrossStatus.COLLAPSED && start.getOffset() > end2.getOffset())), selectionLayout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final Selection m8671h(SelectionLayout selectionLayout) {
            return new Selection(selectionLayout.mo8608g().m8639a(selectionLayout.mo8608g().getRawStartHandleOffset()), selectionLayout.mo8607f().m8639a(selectionLayout.mo8607f().getRawEndHandleOffset()), selectionLayout.mo8604c() == CrossStatus.CROSSED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Selection m8672i(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.m8683e(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1$1
                @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                /* JADX INFO: renamed from: a */
                public final long mo8582a(SelectableInfo selectableInfo, int i3) {
                    return StringHelpersKt.m7223c(selectableInfo.m8640c(), i3);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final Selection m8673j(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.m8683e(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1$1
                @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                /* JADX INFO: renamed from: a */
                public final long mo8582a(SelectableInfo selectableInfo, int i3) {
                    return selectableInfo.getTextLayoutResult().m22348C(i3);
                }
            });
        }

        /* JADX INFO: renamed from: k */
        public final SelectionAdjustment m8674k() {
            return Character;
        }

        /* JADX INFO: renamed from: l */
        public final SelectionAdjustment m8675l() {
            return CharacterWithWordAccelerate;
        }

        /* JADX INFO: renamed from: m */
        public final SelectionAdjustment m8676m() {
            return None;
        }

        /* JADX INFO: renamed from: n */
        public final SelectionAdjustment m8677n() {
            return Paragraph;
        }

        /* JADX INFO: renamed from: o */
        public final SelectionAdjustment m8678o() {
            return Word;
        }
    }

    /* JADX INFO: renamed from: a */
    Selection mo8663a(SelectionLayout layout);
}
