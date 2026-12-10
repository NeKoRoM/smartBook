package androidx.compose.foundation.layout;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005=>?@AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001a\u0010\u0017J/\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001b\u0010\u0017J/\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001c\u0010\u0017J/\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u0017R \u0010#\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!R \u0010&\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001f\u0012\u0004\b%\u0010\u0003\u001a\u0004\b$\u0010!R \u0010-\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u0003\u001a\u0004\b*\u0010+R \u00101\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010)\u0012\u0004\b0\u0010\u0003\u001a\u0004\b/\u0010+R \u00106\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b5\u0010\u0003\u001a\u0004\b\u001e\u00104R \u00108\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u00103\u0012\u0004\b7\u0010\u0003\u001a\u0004\b2\u00104R \u0010:\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u00103\u0012\u0004\b9\u0010\u0003\u001a\u0004\b.\u00104R \u0010<\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u00103\u0012\u0004\b;\u0010\u0003\u001a\u0004\b(\u00104\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "space", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "o", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/ui/Alignment$Horizontal;", "alignment", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", TtmlNode.TAG_P, "(FLandroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "", "totalSize", "", "size", "outPosition", "", "reverseInput", "", CampaignEx.JSON_KEY_AD_K, "(I[I[IZ)V", "j", "([I[IZ)V", "i", C13832nb.f102296q, "m", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "g", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getStart$annotations", "Start", "c", "getEnd$annotations", "End", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "h", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getTop$annotations", "Top", "e", "a", "getBottom$annotations", "Bottom", "f", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "getCenter$annotations", "Center", "getSpaceEvenly$annotations", "SpaceEvenly", "getSpaceBetween$annotations", "SpaceBetween", "getSpaceAround$annotations", "SpaceAround", "Absolute", "Horizontal", "HorizontalOrVertical", "SpacedAligned", "Vertical", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Arrangement {

    /* JADX INFO: renamed from: a */
    public static final Arrangement f7231a = new Arrangement();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Horizontal Start = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Start$1
        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a */
        public /* synthetic */ float getSpacing() {
            return AbstractC0720a.m5679a(this);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5029j(iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5030k(i3, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Start";
        }
    };

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Horizontal End = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$End$1
        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a */
        public /* synthetic */ float getSpacing() {
            return AbstractC0720a.m5679a(this);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5030k(i3, iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5029j(iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#End";
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Vertical Top = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Top$1
        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a */
        public /* synthetic */ float getSpacing() {
            return AbstractC0721b.m5680a(this);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5029j(iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Top";
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Vertical Bottom = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Bottom$1
        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a */
        public /* synthetic */ float getSpacing() {
            return AbstractC0721b.m5680a(this);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5030k(i3, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Bottom";
        }
    };

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final HorizontalOrVertical Center = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$Center$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float spacing = C1840Dp.m23553h(0);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5028i(i3, iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5028i(i3, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5028i(i3, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Center";
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final HorizontalOrVertical SpaceEvenly = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceEvenly$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float spacing = C1840Dp.m23553h(0);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5033n(i3, iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5033n(i3, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5033n(i3, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final HorizontalOrVertical SpaceBetween = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceBetween$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float spacing = C1840Dp.m23553h(0);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5032m(i3, iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5032m(i3, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5032m(i3, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final HorizontalOrVertical SpaceAround = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceAround$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float spacing = C1840Dp.m23553h(0);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.f7231a.m5031l(i3, iArr, iArr2, false);
            } else {
                Arrangement.f7231a.m5031l(i3, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            Arrangement.f7231a.m5031l(i3, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceAround";
        }
    };

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\rR \u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\n\u0010\rR \u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\rR \u0010\u001d\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001b\u0010\rR \u0010!\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u000b\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$Absolute;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "space", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "c", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "a", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getLeft$annotations", "Left", "getCenter", "getCenter$annotations", "Center", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getRight$annotations", "Right", "e", "getSpaceBetween", "getSpaceBetween$annotations", "SpaceBetween", "f", "getSpaceEvenly", "getSpaceEvenly$annotations", "SpaceEvenly", "g", "getSpaceAround", "getSpaceAround$annotations", "SpaceAround", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Immutable
    @SourceDebugExtension
    public static final class Absolute {

        /* JADX INFO: renamed from: a */
        public static final Absolute f7240a = new Absolute();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Horizontal Left = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Left$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5029j(iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final Horizontal Center = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Center$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5028i(i3, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final Horizontal Right = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Right$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5030k(i3, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        };

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final Horizontal SpaceBetween = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceBetween$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5032m(i3, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        };

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final Horizontal SpaceEvenly = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceEvenly$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5033n(i3, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        };

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final Horizontal SpaceAround = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceAround$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float getSpacing() {
                return AbstractC0720a.m5679a(this);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            /* JADX INFO: renamed from: b */
            public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement.f7231a.m5031l(i3, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        };

        private Absolute() {
        }

        /* JADX INFO: renamed from: a */
        public final Horizontal m5036a() {
            return Left;
        }

        /* JADX INFO: renamed from: b */
        public final Horizontal m5037b() {
            return Right;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public final HorizontalOrVertical m5038c(float space) {
            return new SpacedAligned(space, false, null, 0 == true ? 1 : 0);
        }
    }

    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\r8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "", "Landroidx/compose/ui/unit/Density;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "outPositions", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/unit/Density;I[ILandroidx/compose/ui/unit/LayoutDirection;[I)V", "Landroidx/compose/ui/unit/Dp;", "a", "()F", "spacing", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Stable
    @SourceDebugExtension
    public interface Horizontal {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: a */
        float getSpacing();

        /* JADX INFO: renamed from: b */
        void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Stable
    @SourceDebugExtension
    public interface HorizontalOrVertical extends Horizontal, Vertical {

        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class DefaultImpls {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010&R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)R \u0010+\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b \u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/ui/unit/Dp;", "space", "", "rtlMirror", "Lkotlin/Function2;", "", "Landroidx/compose/ui/unit/LayoutDirection;", "alignment", "<init>", "(FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/Density;", "totalSize", "", "sizes", "layoutDirection", "outPositions", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/unit/Density;I[ILandroidx/compose/ui/unit/LayoutDirection;[I)V", "c", "(Landroidx/compose/ui/unit/Density;I[I[I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getSpace-D9Ej5fM", "()F", "Z", "getRtlMirror", "()Z", "Lkotlin/jvm/functions/Function2;", "getAlignment", "()Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "spacing", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Immutable
    @SourceDebugExtension
    public static final /* data */ class SpacedAligned implements HorizontalOrVertical {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float space;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean rtlMirror;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Function2 alignment;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float spacing;

        private SpacedAligned(float f3, boolean z2, Function2 function2) {
            this.space = f3;
            this.rtlMirror = z2;
            this.alignment = function2;
            this.spacing = f3;
        }

        public /* synthetic */ SpacedAligned(float f3, boolean z2, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f3, z2, function2);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* JADX INFO: renamed from: b */
        public void mo5040b(Density density, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            int i4;
            int i5;
            if (iArr.length == 0) {
                return;
            }
            int iMo4391b1 = density.mo4391b1(this.space);
            boolean z2 = this.rtlMirror && layoutDirection == LayoutDirection.Rtl;
            Arrangement arrangement = Arrangement.f7231a;
            if (z2) {
                int length = iArr.length - 1;
                i4 = 0;
                i5 = 0;
                while (-1 < length) {
                    int i6 = iArr[length];
                    int iMin = Math.min(i4, i3 - i6);
                    iArr2[length] = iMin;
                    int iMin2 = Math.min(iMo4391b1, (i3 - iMin) - i6);
                    int i7 = iArr2[length] + i6 + iMin2;
                    length--;
                    i5 = iMin2;
                    i4 = i7;
                }
            } else {
                int length2 = iArr.length;
                int i8 = 0;
                i4 = 0;
                i5 = 0;
                int i9 = 0;
                while (i8 < length2) {
                    int i10 = iArr[i8];
                    int iMin3 = Math.min(i4, i3 - i10);
                    iArr2[i9] = iMin3;
                    int iMin4 = Math.min(iMo4391b1, (i3 - iMin3) - i10);
                    int i11 = iArr2[i9] + i10 + iMin4;
                    i8++;
                    i9++;
                    i5 = iMin4;
                    i4 = i11;
                }
            }
            int i12 = i4 - i5;
            Function2 function2 = this.alignment;
            if (function2 == null || i12 >= i3) {
                return;
            }
            int iIntValue = ((Number) function2.invoke(Integer.valueOf(i3 - i12), layoutDirection)).intValue();
            int length3 = iArr2.length;
            for (int i13 = 0; i13 < length3; i13++) {
                iArr2[i13] = iArr2[i13] + iIntValue;
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: c */
        public void mo5044c(Density density, int i3, int[] iArr, int[] iArr2) {
            mo5040b(density, i3, iArr, LayoutDirection.Ltr, iArr2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpacedAligned)) {
                return false;
            }
            SpacedAligned spacedAligned = (SpacedAligned) other;
            return C1840Dp.m23555j(this.space, spacedAligned.space) && this.rtlMirror == spacedAligned.rtlMirror && Intrinsics.m151739e(this.alignment, spacedAligned.alignment);
        }

        public int hashCode() {
            int iM23556k = ((C1840Dp.m23556k(this.space) * 31) + AbstractC0536a.m3176a(this.rtlMirror)) * 31;
            Function2 function2 = this.alignment;
            return iM23556k + (function2 == null ? 0 : function2.hashCode());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.rtlMirror ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            sb.append((Object) C1840Dp.m23557l(this.space));
            sb.append(", ");
            sb.append(this.alignment);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$Vertical;", "", "Landroidx/compose/ui/unit/Density;", "", "totalSize", "", "sizes", "outPositions", "", "c", "(Landroidx/compose/ui/unit/Density;I[I[I)V", "Landroidx/compose/ui/unit/Dp;", "a", "()F", "spacing", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Stable
    @SourceDebugExtension
    public interface Vertical {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: a */
        float getSpacing();

        /* JADX INFO: renamed from: c */
        void mo5044c(Density density, int i3, int[] iArr, int[] iArr2);
    }

    private Arrangement() {
    }

    /* JADX INFO: renamed from: a */
    public final Vertical m5020a() {
        return Bottom;
    }

    /* JADX INFO: renamed from: b */
    public final HorizontalOrVertical m5021b() {
        return Center;
    }

    /* JADX INFO: renamed from: c */
    public final Horizontal m5022c() {
        return End;
    }

    /* JADX INFO: renamed from: d */
    public final HorizontalOrVertical m5023d() {
        return SpaceAround;
    }

    /* JADX INFO: renamed from: e */
    public final HorizontalOrVertical m5024e() {
        return SpaceBetween;
    }

    /* JADX INFO: renamed from: f */
    public final HorizontalOrVertical m5025f() {
        return SpaceEvenly;
    }

    /* JADX INFO: renamed from: g */
    public final Horizontal m5026g() {
        return Start;
    }

    /* JADX INFO: renamed from: h */
    public final Vertical m5027h() {
        return Top;
    }

    /* JADX INFO: renamed from: i */
    public final void m5028i(int totalSize, int[] size, int[] outPosition, boolean reverseInput) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : size) {
            i4 += i5;
        }
        float f3 = (totalSize - i4) / 2;
        if (!reverseInput) {
            int length = size.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = size[i3];
                outPosition[i6] = Math.round(f3);
                f3 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = size[length2];
            outPosition[length2] = Math.round(f3);
            f3 += i8;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5029j(int[] size, int[] outPosition, boolean reverseInput) {
        int i3 = 0;
        if (!reverseInput) {
            int length = size.length;
            int i4 = 0;
            int i5 = 0;
            while (i3 < length) {
                int i6 = size[i3];
                outPosition[i4] = i5;
                i5 += i6;
                i3++;
                i4++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = size[length2];
            outPosition[length2] = i3;
            i3 += i7;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5030k(int totalSize, int[] size, int[] outPosition, boolean reverseInput) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : size) {
            i4 += i5;
        }
        int i6 = totalSize - i4;
        if (!reverseInput) {
            int length = size.length;
            int i7 = 0;
            while (i3 < length) {
                int i8 = size[i3];
                outPosition[i7] = i6;
                i6 += i8;
                i3++;
                i7++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i9 = size[length2];
            outPosition[length2] = i6;
            i6 += i9;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5031l(int totalSize, int[] size, int[] outPosition, boolean reverseInput) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : size) {
            i4 += i5;
        }
        float length = !(size.length == 0) ? (totalSize - i4) / size.length : 0.0f;
        float f3 = length / 2;
        if (reverseInput) {
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i6 = size[length2];
                outPosition[length2] = Math.round(f3);
                f3 += i6 + length;
            }
            return;
        }
        int length3 = size.length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = size[i3];
            outPosition[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5032m(int totalSize, int[] size, int[] outPosition, boolean reverseInput) {
        if (size.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : size) {
            i4 += i5;
        }
        float fMax = (totalSize - i4) / Math.max(ArraysKt.m151004u0(size), 1);
        float f3 = (reverseInput && size.length == 1) ? fMax : 0.0f;
        if (reverseInput) {
            for (int length = size.length - 1; -1 < length; length--) {
                int i6 = size[length];
                outPosition[length] = Math.round(f3);
                f3 += i6 + fMax;
            }
            return;
        }
        int length2 = size.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = size[i3];
            outPosition[i7] = Math.round(f3);
            f3 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5033n(int totalSize, int[] size, int[] outPosition, boolean reverseInput) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : size) {
            i4 += i5;
        }
        float length = (totalSize - i4) / (size.length + 1);
        if (reverseInput) {
            float f3 = length;
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i6 = size[length2];
                outPosition[length2] = Math.round(f3);
                f3 += i6 + length;
            }
            return;
        }
        int length3 = size.length;
        float f4 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = size[i3];
            outPosition[i7] = Math.round(f4);
            f4 += i8 + length;
            i3++;
            i7++;
        }
    }

    /* JADX INFO: renamed from: o */
    public final HorizontalOrVertical m5034o(float space) {
        return new SpacedAligned(space, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$1
            /* JADX INFO: renamed from: b */
            public final Integer m5047b(int i3, LayoutDirection layoutDirection) {
                return Integer.valueOf(Alignment.INSTANCE.m16919k().mo16924a(0, i3, layoutDirection));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m5047b(((Number) obj).intValue(), (LayoutDirection) obj2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: p */
    public final Horizontal m5035p(float space, final Alignment.Horizontal alignment) {
        return new SpacedAligned(space, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$2
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final Integer m5048b(int i3, LayoutDirection layoutDirection) {
                return Integer.valueOf(alignment.mo16924a(0, i3, layoutDirection));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m5048b(((Number) obj).intValue(), (LayoutDirection) obj2);
            }
        }, null);
    }
}
