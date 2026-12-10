package org.jetbrains.compose.resources.vector;

import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.TileMode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0004\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001d\u0010\u0014\u001a\u00020\u0013*\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"", "color", "", "a", "(Ljava/lang/String;)I", "fillType", "Landroidx/compose/ui/graphics/PathFillType;", "c", "strokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "strokeJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "e", "tileMode", "Landroidx/compose/ui/graphics/TileMode;", "f", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Landroidx/compose/ui/unit/Density;)F", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ValueParsersKt {
    /* JADX INFO: renamed from: a */
    public static final int m163771a(String color) {
        int iM158092e;
        int i3;
        int iM158092e2;
        Intrinsics.m151744j(color, "color");
        if (!StringsKt.m157971R(color, "#", false, 2, null)) {
            throw new IllegalArgumentException(("Invalid color value " + color).toString());
        }
        int length = color.length();
        if (length != 4) {
            if (length == 5) {
                String strSubstring = color.substring(1);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                iM158092e = UStringsKt.m158092e(strSubstring, 16);
                i3 = (((iM158092e >> 12) & 15) * 285212672) | (((iM158092e >> 8) & 15) * 1114112);
            } else {
                if (length != 7) {
                    if (length != 9) {
                        return -16777216;
                    }
                    String strSubstring2 = color.substring(1);
                    Intrinsics.m151743i(strSubstring2, "substring(...)");
                    return UStringsKt.m158092e(strSubstring2, 16);
                }
                String strSubstring3 = color.substring(1);
                Intrinsics.m151743i(strSubstring3, "substring(...)");
                iM158092e2 = UStringsKt.m158092e(strSubstring3, 16);
            }
            return (-16777216) | iM158092e2;
        }
        String strSubstring4 = color.substring(1);
        Intrinsics.m151743i(strSubstring4, "substring(...)");
        iM158092e = UStringsKt.m158092e(strSubstring4, 16);
        i3 = ((iM158092e >> 8) & 15) * 1114112;
        iM158092e2 = ((iM158092e & 15) * 17) | i3 | (((iM158092e >> 4) & 15) * 4352);
        return (-16777216) | iM158092e2;
    }

    /* JADX INFO: renamed from: b */
    public static final float m163772b(String str, Density density) {
        Intrinsics.m151744j(density, "density");
        if (str == null) {
            return C1840Dp.m23553h(0.0f);
        }
        if (StringsKt.m157980z(str, "dp", false, 2, null)) {
            return C1840Dp.m23553h(Float.parseFloat(StringsKt.m157986F0(str, "dp")));
        }
        if (StringsKt.m157980z(str, "px", false, 2, null)) {
            return density.mo4395z0(Float.parseFloat(StringsKt.m157986F0(str, "px")));
        }
        throw new UnsupportedOperationException("value should ends with dp or px");
    }

    /* JADX INFO: renamed from: c */
    public static final int m163773c(String fillType) {
        Intrinsics.m151744j(fillType, "fillType");
        if (Intrinsics.m151739e(fillType, "nonZero")) {
            return PathFillType.INSTANCE.m18050b();
        }
        if (Intrinsics.m151739e(fillType, "evenOdd")) {
            return PathFillType.INSTANCE.m18049a();
        }
        throw new UnsupportedOperationException("unknown fillType: " + fillType);
    }

    /* JADX INFO: renamed from: d */
    public static final int m163774d(String strokeCap) {
        Intrinsics.m151744j(strokeCap, "strokeCap");
        int iHashCode = strokeCap.hashCode();
        if (iHashCode != -894674659) {
            if (iHashCode != 3035667) {
                if (iHashCode == 108704142 && strokeCap.equals("round")) {
                    return StrokeCap.INSTANCE.m18177b();
                }
            } else if (strokeCap.equals("butt")) {
                return StrokeCap.INSTANCE.m18176a();
            }
        } else if (strokeCap.equals("square")) {
            return StrokeCap.INSTANCE.m18178c();
        }
        throw new UnsupportedOperationException("unknown strokeCap: " + strokeCap);
    }

    /* JADX INFO: renamed from: e */
    public static final int m163775e(String strokeJoin) {
        Intrinsics.m151744j(strokeJoin, "strokeJoin");
        int iHashCode = strokeJoin.hashCode();
        if (iHashCode != 93630586) {
            if (iHashCode != 103906565) {
                if (iHashCode == 108704142 && strokeJoin.equals("round")) {
                    return StrokeJoin.INSTANCE.m18191c();
                }
            } else if (strokeJoin.equals("miter")) {
                return StrokeJoin.INSTANCE.m18190b();
            }
        } else if (strokeJoin.equals("bevel")) {
            return StrokeJoin.INSTANCE.m18189a();
        }
        throw new UnsupportedOperationException("unknown strokeJoin: " + strokeJoin);
    }

    /* JADX INFO: renamed from: f */
    public static final int m163776f(String tileMode) {
        Intrinsics.m151744j(tileMode, "tileMode");
        int iHashCode = tileMode.hashCode();
        if (iHashCode != -1073910849) {
            if (iHashCode != -436781190) {
                if (iHashCode == 94742715 && tileMode.equals("clamp")) {
                    return TileMode.INSTANCE.m18202a();
                }
            } else if (tileMode.equals("repeated")) {
                return TileMode.INSTANCE.m18205d();
            }
        } else if (tileMode.equals("mirror")) {
            return TileMode.INSTANCE.m18204c();
        }
        throw new UnsupportedOperationException("unknown tileMode: " + tileMode);
    }
}
