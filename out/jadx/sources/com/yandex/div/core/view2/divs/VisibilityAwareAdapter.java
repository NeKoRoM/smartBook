package com.yandex.div.core.view2.divs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.android.billingclient.api.BillingClient;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13588if;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.core.AbstractC19027a;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div2.DivVisibility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0007\b \u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u00013B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\"\u0010!R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R \u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b+\u0010!R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0015\u00102\u001a\u00020'*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u00101¨\u00064"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/VisibilityAwareAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "<init>", "(Ljava/util/List;)V", "Lkotlin/collections/IndexedValue;", "Lcom/yandex/div2/DivVisibility;", "newVisibility", "", CampaignEx.JSON_KEY_AD_Q, "(Lkotlin/collections/IndexedValue;Lcom/yandex/div2/DivVisibility;)V", "r", "()V", TtmlNode.TAG_P, "", C14170v8.h.f104147L, "o", "(I)V", "m", "positionStart", "itemCount", C13832nb.f102296q, "(II)V", "getItemCount", "()I", "", "j", "Ljava/util/List;", "()Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "_visibleItems", "l", "visibleItems", "", "", "Ljava/util/Map;", "visibilityMap", "Lcom/yandex/div/core/Disposable;", "getSubscriptions", BillingClient.FeatureType.SUBSCRIPTIONS, "", "i", "()Ljava/lang/Iterable;", "indexedItems", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;)Z", C13588if.f100689k, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class VisibilityAwareAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements ExpressionSubscriber {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List _visibleItems;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List visibleItems;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Map visibilityMap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List subscriptions;

    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\f\u001a\u00020\u000b\"\b\b\u0001\u0010\u0004*\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000f*\u0004\u0018\u00010\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/VisibilityAwareAdapter$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/collections/IndexedValue;", "c", "(Ljava/util/List;)Ljava/util/List;", "", "item", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;Lkotlin/collections/IndexedValue;)I", "Lcom/yandex/div2/DivVisibility;", "", "e", "(Lcom/yandex/div2/DivVisibility;)Z", C13588if.f100689k, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final List m122034c(final List list) {
            return new AbstractList<Object>() { // from class: com.yandex.div.core.view2.divs.VisibilityAwareAdapter$Companion$dropIndex$1
                @Override // kotlin.collections.AbstractList, java.util.List
                public Object get(int index) {
                    return ((IndexedValue) list.get(index)).m151182d();
                }

                @Override // kotlin.collections.AbstractCollection
                public int getSize() {
                    return list.size();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final int m122035d(List list, IndexedValue indexedValue) {
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((IndexedValue) it.next()).m151181c() > indexedValue.m151181c()) {
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : list.size();
            list.add(iIntValue, indexedValue);
            return iIntValue;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m122036e(DivVisibility divVisibility) {
            return (divVisibility == null || divVisibility == DivVisibility.GONE) ? false : true;
        }
    }

    public VisibilityAwareAdapter(List items) {
        Intrinsics.m151744j(items, "items");
        this.items = CollectionsKt.m151143r1(items);
        ArrayList arrayList = new ArrayList();
        this._visibleItems = arrayList;
        this.visibleItems = INSTANCE.m122034c(arrayList);
        this.visibilityMap = new LinkedHashMap();
        this.subscriptions = new ArrayList();
        m122031r();
        m122030p();
    }

    /* JADX INFO: renamed from: i */
    private final Iterable m122022i() {
        return CollectionsKt.m151155x1(this.items);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m122023q(IndexedValue indexedValue, DivVisibility divVisibility) {
        Boolean bool = (Boolean) this.visibilityMap.get(indexedValue.m151182d());
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Companion companion = INSTANCE;
        boolean zM122036e = companion.m122036e(divVisibility);
        if (!zBooleanValue && zM122036e) {
            mo122027m(companion.m122035d(this._visibleItems, indexedValue));
        } else if (zBooleanValue && !zM122036e) {
            int iIndexOf = this._visibleItems.indexOf(indexedValue);
            this._visibleItems.remove(iIndexOf);
            mo122029o(iIndexOf);
        }
        this.visibilityMap.put(indexedValue.m151182d(), Boolean.valueOf(zM122036e));
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo120776c(Disposable disposable) {
        AbstractC19027a.m123293a(this, disposable);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo120777f() {
        AbstractC19027a.m123294b(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.visibleItems.size();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: getSubscriptions, reason: from getter */
    public List getCom.android.billingclient.api.BillingClient.FeatureType.SUBSCRIPTIONS java.lang.String() {
        return this.subscriptions;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final List getVisibleItems() {
        return this.visibleItems;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m122026l(DivItemBuilderResult divItemBuilderResult) {
        Intrinsics.m151744j(divItemBuilderResult, "<this>");
        return Intrinsics.m151739e(this.visibilityMap.get(divItemBuilderResult), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: m */
    protected void mo122027m(int position) {
        notifyItemInserted(position);
    }

    /* JADX INFO: renamed from: n */
    protected void mo122028n(int positionStart, int itemCount) {
        notifyItemRangeInserted(positionStart, itemCount);
    }

    /* JADX INFO: renamed from: o */
    protected void mo122029o(int position) {
        notifyItemRemoved(position);
    }

    /* JADX INFO: renamed from: p */
    public final void m122030p() {
        for (final IndexedValue indexedValue : m122022i()) {
            mo120776c(((DivItemBuilderResult) indexedValue.m151182d()).m123281c().m124531d().getVisibility().mo124186f(((DivItemBuilderResult) indexedValue.m151182d()).m123282d(), new Function1<DivVisibility, Unit>() { // from class: com.yandex.div.core.view2.divs.VisibilityAwareAdapter$subscribeOnElements$1$subscription$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m122037b(DivVisibility it) {
                    Intrinsics.m151744j(it, "it");
                    this.f133609g.m122023q(indexedValue, it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m122037b((DivVisibility) obj);
                    return Unit.f175455a;
                }
            }));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m122031r() {
        this._visibleItems.clear();
        this.visibilityMap.clear();
        for (IndexedValue indexedValue : m122022i()) {
            boolean zM122036e = INSTANCE.m122036e((DivVisibility) ((DivItemBuilderResult) indexedValue.m151182d()).m123281c().m124531d().getVisibility().mo124184c(((DivItemBuilderResult) indexedValue.m151182d()).m123282d()));
            this.visibilityMap.put(indexedValue.m151182d(), Boolean.valueOf(zM122036e));
            if (zM122036e) {
                this._visibleItems.add(indexedValue);
            }
        }
    }

    @Override // com.yandex.div.core.view2.Releasable
    public /* synthetic */ void release() {
        AbstractC19027a.m123295c(this);
    }
}
