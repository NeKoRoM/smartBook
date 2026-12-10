package com.yandex.div.core.view2.reuse;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div2.Div;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0003R<\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001b0\u001aj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001b`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Lcom/yandex/div/core/view2/reuse/ExistingToken;", "token", "", "a", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;)V", "", "hash", "e", "(I)Lcom/yandex/div/core/view2/reuse/ExistingToken;", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "f", "(Lcom/yandex/div2/Div;)Lcom/yandex/div/core/view2/reuse/ExistingToken;", "Landroid/view/View;", "c", "(Lcom/yandex/div2/Div;)Landroid/view/View;", "g", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/HashMap;", "Ljava/util/LinkedList;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "reusable", "", "Ljava/util/Map;", "viewIndexShift", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ReusableTokenList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HashMap reusable = new HashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map viewIndexShift = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m122533a(ExistingToken token) {
        Intrinsics.m151744j(token, "token");
        int iM122542c = token.getDivHash();
        HashMap map = this.reusable;
        Integer numValueOf = Integer.valueOf(iM122542c);
        Object linkedList = map.get(numValueOf);
        if (linkedList == null) {
            linkedList = new LinkedList();
            map.put(numValueOf, linkedList);
        }
        ((LinkedList) linkedList).add(token);
    }

    /* JADX INFO: renamed from: b */
    public final void m122534b() {
        this.reusable.clear();
        this.viewIndexShift.clear();
    }

    /* JADX INFO: renamed from: c */
    public final View m122535c(Div div) {
        ExistingToken existingToken;
        Intrinsics.m151744j(div, "div");
        int iM124530b = div.m124530b();
        Map map = this.viewIndexShift;
        Integer numValueOf = Integer.valueOf(iM124530b);
        Object obj = map.get(numValueOf);
        if (obj == null) {
            obj = 0;
            map.put(numValueOf, obj);
        }
        int iIntValue = ((Number) obj).intValue();
        LinkedList linkedList = (LinkedList) this.reusable.get(Integer.valueOf(iM124530b));
        if (linkedList == null || (existingToken = (ExistingToken) CollectionsKt.m151154x0(linkedList, iIntValue)) == null) {
            return null;
        }
        this.viewIndexShift.put(Integer.valueOf(iM124530b), Integer.valueOf(iIntValue + 1));
        ViewParent parent = existingToken.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(existingToken.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String());
        }
        return existingToken.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m122536d() {
        return this.reusable.isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public final ExistingToken m122537e(int hash) {
        LinkedList linkedList = (LinkedList) this.reusable.get(Integer.valueOf(hash));
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        ExistingToken existingToken = (ExistingToken) linkedList.pop();
        Collection collection = (Collection) this.reusable.get(Integer.valueOf(hash));
        if (collection == null || collection.isEmpty()) {
            this.reusable.remove(Integer.valueOf(hash));
        }
        return existingToken;
    }

    /* JADX INFO: renamed from: f */
    public final ExistingToken m122538f(Div div) {
        Intrinsics.m151744j(div, "div");
        return m122537e(div.m124530b());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m122539g(ExistingToken token) {
        Object next;
        Intrinsics.m151744j(token, "token");
        LinkedList linkedList = (LinkedList) this.reusable.get(Integer.valueOf(token.getDivHash()));
        if (linkedList == null) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m151739e(((ExistingToken) next).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String(), token.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String())) {
                return TypeIntrinsics.m151797a(linkedList).remove(next);
            }
        }
        next = null;
        return TypeIntrinsics.m151797a(linkedList).remove(next);
    }
}
