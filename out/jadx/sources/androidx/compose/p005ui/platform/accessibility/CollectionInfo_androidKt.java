package androidx.compose.p005ui.platform.accessibility;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.semantics.CollectionInfo;
import androidx.compose.p005ui.semantics.CollectionItemInfo;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00160\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001b\u001a\u00020\b*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "node", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "", "items", "a", "(Ljava/util/List;)Z", "Landroidx/compose/ui/semantics/CollectionInfo;", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionInfoCompat;", "kotlin.jvm.PlatformType", "f", "(Landroidx/compose/ui/semantics/CollectionInfo;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionInfoCompat;", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "itemNode", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionItemInfoCompat;", "g", "(Landroidx/compose/ui/semantics/CollectionItemInfo;Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionItemInfoCompat;", "c", "(Landroidx/compose/ui/semantics/CollectionInfo;)Z", "isLazyCollection", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CollectionInfo_androidKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m21481a(List list) {
        List listN;
        long packedValue;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() == 0 || list.size() == 1) {
            listN = CollectionsKt.m151042n();
        } else {
            listN = new ArrayList();
            Object obj = list.get(0);
            int iP = CollectionsKt.m151044p(list);
            int i3 = 0;
            while (i3 < iP) {
                i3++;
                Object obj2 = list.get(i3);
                SemanticsNode semanticsNode = (SemanticsNode) obj2;
                SemanticsNode semanticsNode2 = (SemanticsNode) obj;
                listN.add(Offset.m17453d(OffsetKt.m17475a(Math.abs(Offset.m17462m(semanticsNode2.m21763i().m17494m()) - Offset.m17462m(semanticsNode.m21763i().m17494m())), Math.abs(Offset.m17463n(semanticsNode2.m21763i().m17494m()) - Offset.m17463n(semanticsNode.m21763i().m17494m())))));
                obj = obj2;
            }
        }
        if (listN.size() == 1) {
            packedValue = ((Offset) CollectionsKt.m151148u0(listN)).getPackedValue();
        } else {
            if (listN.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objU0 = CollectionsKt.m151148u0(listN);
            int iP2 = CollectionsKt.m151044p(listN);
            if (1 <= iP2) {
                int i4 = 1;
                while (true) {
                    objU0 = Offset.m17453d(Offset.m17467r(((Offset) objU0).getPackedValue(), ((Offset) listN.get(i4)).getPackedValue()));
                    if (i4 == iP2) {
                        break;
                    }
                    i4++;
                }
            }
            packedValue = ((Offset) objU0).getPackedValue();
        }
        return Offset.m17463n(packedValue) < Offset.m17462m(packedValue);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21482b(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfigurationM21767n = semanticsNode.m21767n();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        return (SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21803a()) == null && SemanticsConfigurationKt.m21744a(semanticsNode.m21767n(), semanticsProperties.m21828z()) == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m21483c(CollectionInfo collectionInfo) {
        return collectionInfo.getRowCount() < 0 || collectionInfo.getColumnCount() < 0;
    }

    /* JADX INFO: renamed from: d */
    public static final void m21484d(SemanticsNode semanticsNode, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        SemanticsConfiguration semanticsConfigurationM21767n = semanticsNode.m21767n();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        CollectionInfo collectionInfo = (CollectionInfo) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21803a());
        if (collectionInfo != null) {
            accessibilityNodeInfoCompat.m28386r0(m21486f(collectionInfo));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (SemanticsConfigurationKt.m21744a(semanticsNode.m21767n(), semanticsProperties.m21828z()) != null) {
            List listM21773t = semanticsNode.m21773t();
            int size = listM21773t.size();
            for (int i3 = 0; i3 < size; i3++) {
                SemanticsNode semanticsNode2 = (SemanticsNode) listM21773t.get(i3);
                if (semanticsNode2.m21767n().m21733d(SemanticsProperties.f29582a.m21794A())) {
                    arrayList.add(semanticsNode2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zM21481a = m21481a(arrayList);
        accessibilityNodeInfoCompat.m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(zM21481a ? 1 : arrayList.size(), zM21481a ? arrayList.size() : 1, false, 0));
    }

    /* JADX INFO: renamed from: e */
    public static final void m21485e(SemanticsNode semanticsNode, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        SemanticsConfiguration semanticsConfigurationM21767n = semanticsNode.m21767n();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        CollectionItemInfo collectionItemInfo = (CollectionItemInfo) SemanticsConfigurationKt.m21744a(semanticsConfigurationM21767n, semanticsProperties.m21804b());
        if (collectionItemInfo != null) {
            accessibilityNodeInfoCompat.m28388s0(m21487g(collectionItemInfo, semanticsNode));
        }
        SemanticsNode semanticsNodeM21771r = semanticsNode.m21771r();
        if (semanticsNodeM21771r == null || SemanticsConfigurationKt.m21744a(semanticsNodeM21771r.m21767n(), semanticsProperties.m21828z()) == null) {
            return;
        }
        CollectionInfo collectionInfo = (CollectionInfo) SemanticsConfigurationKt.m21744a(semanticsNodeM21771r.m21767n(), semanticsProperties.m21803a());
        if ((collectionInfo == null || !m21483c(collectionInfo)) && semanticsNode.m21767n().m21733d(semanticsProperties.m21794A())) {
            ArrayList arrayList = new ArrayList();
            List listM21773t = semanticsNodeM21771r.m21773t();
            int size = listM21773t.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                SemanticsNode semanticsNode2 = (SemanticsNode) listM21773t.get(i4);
                if (semanticsNode2.m21767n().m21733d(SemanticsProperties.f29582a.m21794A())) {
                    arrayList.add(semanticsNode2);
                    if (semanticsNode2.getLayoutNode().m20226q0() < semanticsNode.getLayoutNode().m20226q0()) {
                        i3++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zM21481a = m21481a(arrayList);
            AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemInfoCompatM28434a = AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(zM21481a ? 0 : i3, 1, zM21481a ? i3 : 0, 1, false, ((Boolean) semanticsNode.m21767n().m21737j(SemanticsProperties.f29582a.m21794A(), new Function0<Boolean>() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            })).booleanValue());
            if (collectionItemInfoCompatM28434a != null) {
                accessibilityNodeInfoCompat.m28388s0(collectionItemInfoCompatM28434a);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static final AccessibilityNodeInfoCompat.CollectionInfoCompat m21486f(CollectionInfo collectionInfo) {
        return AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(collectionInfo.getRowCount(), collectionInfo.getColumnCount(), false, 0);
    }

    /* JADX INFO: renamed from: g */
    private static final AccessibilityNodeInfoCompat.CollectionItemInfoCompat m21487g(CollectionItemInfo collectionItemInfo, SemanticsNode semanticsNode) {
        return AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(collectionItemInfo.getRowIndex(), collectionItemInfo.getRowSpan(), collectionItemInfo.getColumnIndex(), collectionItemInfo.getColumnSpan(), false, ((Boolean) semanticsNode.m21767n().m21737j(SemanticsProperties.f29582a.m21794A(), new Function0<Boolean>() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        })).booleanValue());
    }
}
