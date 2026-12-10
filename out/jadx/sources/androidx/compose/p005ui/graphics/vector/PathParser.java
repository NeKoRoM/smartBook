package androidx.compose.p005ui.graphics.vector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/PathParser;", "", "<init>", "()V", "", "pathData", "a", "(Ljava/lang/String;)Landroidx/compose/ui/graphics/vector/PathParser;", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ArrayList;", "nodes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "Ljava/util/ArrayList;", "", "[F", "nodeData", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PathParser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ArrayList nodes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private float[] nodeData = new float[64];

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ArrayList m18944c(PathParser pathParser, String str, ArrayList arrayList, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            arrayList = new ArrayList();
        }
        return pathParser.m18946b(str, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final PathParser m18945a(String pathData) {
        ArrayList arrayList = this.nodes;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.nodes = arrayList;
        } else {
            arrayList.clear();
        }
        m18946b(pathData, arrayList);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m18946b(String pathData, ArrayList nodes) {
        int i3;
        char cCharAt;
        int i4;
        int length = pathData.length();
        int i5 = 0;
        while (i5 < length && Intrinsics.m151746l(pathData.charAt(i5), 32) <= 0) {
            i5++;
        }
        while (length > i5 && Intrinsics.m151746l(pathData.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i6 = 0;
        while (i5 < length) {
            while (true) {
                i3 = i5 + 1;
                cCharAt = pathData.charAt(i5);
                int i7 = cCharAt | ' ';
                if ((i7 - 97) * (i7 - 122) <= 0 && i7 != 101) {
                    break;
                }
                if (i3 >= length) {
                    cCharAt = 0;
                    break;
                }
                i5 = i3;
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i6 = 0;
                    while (true) {
                        if (i3 >= length || Intrinsics.m151746l(pathData.charAt(i3), 32) > 0) {
                            long jM18786a = FastFloatParserKt.m18786a(pathData, i3, length);
                            i4 = (int) (jM18786a >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM18786a & 4294967295L));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = this.nodeData;
                                int i8 = i6 + 1;
                                fArr[i6] = fIntBitsToFloat;
                                if (i8 >= fArr.length) {
                                    float[] fArr2 = new float[i8 * 2];
                                    this.nodeData = fArr2;
                                    ArraysKt.m150875l(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i6 = i8;
                            }
                            while (i4 < length && pathData.charAt(i4) == ',') {
                                i4++;
                            }
                            if (i4 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i3 = i4;
                        } else {
                            i3++;
                        }
                    }
                    i3 = i4;
                }
                PathNodeKt.m18941a(cCharAt, nodes, this.nodeData, i6);
            }
            i5 = i3;
        }
        return nodes;
    }

    /* JADX INFO: renamed from: d */
    public final List m18947d() {
        ArrayList arrayList = this.nodes;
        return arrayList != null ? arrayList : CollectionsKt.m151042n();
    }
}
