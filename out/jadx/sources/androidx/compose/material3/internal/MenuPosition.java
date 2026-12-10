package androidx.compose.material3.internal;

import androidx.compose.p005ui.AbsoluteAlignment;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material3/internal/MenuPosition;", "", "<init>", "()V", "", "offset", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", CampaignEx.JSON_KEY_AD_K, "(I)Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "e", "margin", "g", "i", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "m", "(I)Landroidx/compose/material3/internal/MenuPosition$Vertical;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "c", "Horizontal", "Vertical", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MenuPosition {

    /* JADX INFO: renamed from: a */
    public static final MenuPosition f22461a = new MenuPosition();

    /* JADX INFO: loaded from: classes9.dex */
    @Stable
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "", "Landroidx/compose/ui/unit/IntRect;", "anchorBounds", "Landroidx/compose/ui/unit/IntSize;", "windowSize", "", "menuWidth", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "a", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Horizontal {
        /* JADX INFO: renamed from: a */
        int mo13642a(IntRect anchorBounds, long windowSize, int menuWidth, LayoutDirection layoutDirection);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Stable
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/material3/internal/MenuPosition$Vertical;", "", "Landroidx/compose/ui/unit/IntRect;", "anchorBounds", "Landroidx/compose/ui/unit/IntSize;", "windowSize", "", "menuHeight", "a", "(Landroidx/compose/ui/unit/IntRect;JI)I", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Vertical {
        /* JADX INFO: renamed from: a */
        int mo13643a(IntRect anchorBounds, long windowSize, int menuHeight);
    }

    private MenuPosition() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Vertical m13829b(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13835a(i3);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Horizontal m13830f(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13838e(i3);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Horizontal m13831h(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13839g(i3);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Horizontal m13832j(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13840i(i3);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Horizontal m13833l(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13841k(i3);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Vertical m13834n(MenuPosition menuPosition, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return menuPosition.m13842m(i3);
    }

    /* JADX INFO: renamed from: a */
    public final Vertical m13835a(int offset) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(companion.m16909a(), companion.m16920l(), offset);
    }

    /* JADX INFO: renamed from: c */
    public final Vertical m13836c(int margin) {
        return new WindowAlignmentMarginPosition.Vertical(Alignment.INSTANCE.m16909a(), margin);
    }

    /* JADX INFO: renamed from: d */
    public final Vertical m13837d(int offset) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(companion.m16917i(), companion.m16920l(), offset);
    }

    /* JADX INFO: renamed from: e */
    public final Horizontal m13838e(int offset) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Horizontal(companion.m16918j(), companion.m16918j(), offset);
    }

    /* JADX INFO: renamed from: g */
    public final Horizontal m13839g(int margin) {
        return new WindowAlignmentMarginPosition.Horizontal(AbsoluteAlignment.f25885a.m16902a(), margin);
    }

    /* JADX INFO: renamed from: i */
    public final Horizontal m13840i(int margin) {
        return new WindowAlignmentMarginPosition.Horizontal(AbsoluteAlignment.f25885a.m16903b(), margin);
    }

    /* JADX INFO: renamed from: k */
    public final Horizontal m13841k(int offset) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Horizontal(companion.m16919k(), companion.m16919k(), offset);
    }

    /* JADX INFO: renamed from: m */
    public final Vertical m13842m(int offset) {
        Alignment.Companion companion = Alignment.INSTANCE;
        return new AnchorAlignmentOffsetPosition.Vertical(companion.m16920l(), companion.m16909a(), offset);
    }

    /* JADX INFO: renamed from: o */
    public final Vertical m13843o(int margin) {
        return new WindowAlignmentMarginPosition.Vertical(Alignment.INSTANCE.m16920l(), margin);
    }
}
