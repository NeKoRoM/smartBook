package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.C4441hl;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class MaxRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements MaxAdPlacer.Listener {

    /* JADX INFO: renamed from: a */
    private final MaxAdPlacer f61049a;

    /* JADX INFO: renamed from: b */
    private final RecyclerView.Adapter f61050b;

    /* JADX INFO: renamed from: c */
    private final C5381b f61051c;

    /* JADX INFO: renamed from: d */
    private RecyclerView f61052d;

    /* JADX INFO: renamed from: e */
    private C4441hl f61053e;

    /* JADX INFO: renamed from: f */
    private MaxAdPlacer.Listener f61054f;

    /* JADX INFO: renamed from: g */
    private int f61055g;

    /* JADX INFO: renamed from: h */
    private AdPositionBehavior f61056h;

    /* JADX INFO: loaded from: classes8.dex */
    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class MaxAdRecyclerViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f61058a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.f61058a = (ViewGroup) view.findViewById(C5388R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.f61058a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter$a */
    class C5380a implements C4441hl.a {
        C5380a() {
        }

        @Override // com.applovin.impl.C4441hl.a
        /* JADX INFO: renamed from: a */
        public void mo48575a(int i3, int i4) {
            MaxRecyclerAdapter.this.f61049a.updateFillablePositions(i3, Math.min(i4 + MaxRecyclerAdapter.this.f61055g, MaxRecyclerAdapter.this.getItemCount() - 1));
        }
    }

    /* JADX INFO: renamed from: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter$b */
    /* JADX INFO: loaded from: classes3.dex */
    private class C5381b extends RecyclerView.AdapterDataObserver {
        private C5381b() {
        }

        /* synthetic */ C5381b(MaxRecyclerAdapter maxRecyclerAdapter, C5380a c5380a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i3, int i4) {
            int adjustedPosition = MaxRecyclerAdapter.this.f61049a.getAdjustedPosition(i3);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.f61049a.getAdjustedPosition((i3 + i4) - 1) - adjustedPosition) + 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i3, int i4) {
            boolean z2 = i3 + i4 >= MaxRecyclerAdapter.this.f61050b.getItemCount();
            if (MaxRecyclerAdapter.this.f61056h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f61056h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z2)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f61049a.getAdjustedPosition(i3);
            for (int i5 = 0; i5 < i4; i5++) {
                MaxRecyclerAdapter.this.f61049a.insertItem(adjustedPosition);
            }
            MaxRecyclerAdapter.this.notifyItemRangeInserted(adjustedPosition, i4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i3, int i4, int i5) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i3, int i4) {
            int itemCount = MaxRecyclerAdapter.this.f61050b.getItemCount();
            boolean z2 = i3 + i4 >= itemCount;
            if (MaxRecyclerAdapter.this.f61056h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f61056h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z2)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f61049a.getAdjustedPosition(i3);
            int adjustedCount = MaxRecyclerAdapter.this.f61049a.getAdjustedCount(itemCount + i4);
            for (int i5 = 0; i5 < i4; i5++) {
                MaxRecyclerAdapter.this.f61049a.removeItem(adjustedPosition);
            }
            int adjustedCount2 = MaxRecyclerAdapter.this.f61049a.getAdjustedCount(itemCount);
            int size = adjustedCount - adjustedCount2;
            Collection<Integer> collectionClearTrailingAds = MaxRecyclerAdapter.this.f61049a.clearTrailingAds(adjustedCount2 - 1);
            if (!collectionClearTrailingAds.isEmpty()) {
                size += collectionClearTrailingAds.size();
            }
            MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (size - i4), size);
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, RecyclerView.Adapter adapter, Activity activity) {
        C5381b c5381b = new C5381b(this, null);
        this.f61051c = c5381b;
        this.f61055g = 8;
        this.f61056h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.f61049a = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(adapter.hasStableIds());
        this.f61050b = adapter;
        adapter.registerAdapterDataObserver(c5381b);
    }

    /* JADX INFO: renamed from: a */
    private int m54592a(int i3) {
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f61052d.getContext(), this.f61052d.getWidth());
        RecyclerView.LayoutManager layoutManager = this.f61052d.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            return layoutManager instanceof StaggeredGridLayoutManager ? iPxToDp / ((StaggeredGridLayoutManager) layoutManager).m40209q0() : iPxToDp;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        return (iPxToDp / gridLayoutManager.m39820u0()) * gridLayoutManager.m39821y0().mo39823f(i3);
    }

    public void destroy() {
        try {
            this.f61050b.unregisterAdapterDataObserver(this.f61051c);
        } catch (Exception unused) {
        }
        this.f61049a.destroy();
        C4441hl c4441hl = this.f61053e;
        if (c4441hl != null) {
            c4441hl.m48571a();
        }
    }

    public MaxAdPlacer getAdPlacer() {
        return this.f61049a;
    }

    public int getAdjustedPosition(int i3) {
        return this.f61049a.getAdjustedPosition(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f61049a.getAdjustedCount(this.f61050b.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i3) {
        if (this.f61050b.hasStableIds()) {
            return this.f61049a.isFilledPosition(i3) ? this.f61049a.getAdItemId(i3) : this.f61050b.getItemId(this.f61049a.getOriginalPosition(i3));
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i3) {
        if (this.f61049a.isAdPosition(i3)) {
            return -42;
        }
        return this.f61050b.getItemViewType(this.f61049a.getOriginalPosition(i3));
    }

    public int getOriginalPosition(int i3) {
        return this.f61049a.getOriginalPosition(i3);
    }

    public void loadAds() {
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f61054f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int i3) {
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int i3) {
        MaxAdPlacer.Listener listener = this.f61054f;
        if (listener != null) {
            listener.onAdRemoved(i3);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f61054f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f61052d = recyclerView;
        C4441hl c4441hl = new C4441hl(recyclerView);
        this.f61053e = c4441hl;
        c4441hl.m48573a(new C5380a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i3) {
        this.f61053e.m48572a(viewHolder.itemView, i3);
        if (!this.f61049a.isAdPosition(i3)) {
            this.f61050b.onBindViewHolder(viewHolder, this.f61049a.getOriginalPosition(i3));
            return;
        }
        AppLovinSdkUtils.Size adSize = this.f61049a.getAdSize(i3, m54592a(i3));
        ViewGroup containerView = ((MaxAdRecyclerViewHolder) viewHolder).getContainerView();
        ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
        if (adSize == AppLovinSdkUtils.Size.ZERO) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
        } else {
            layoutParams.width = adSize.getWidth() < 0 ? adSize.getWidth() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
            layoutParams.height = adSize.getHeight() < 0 ? adSize.getHeight() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
            containerView.setLayoutParams(layoutParams);
            this.f61049a.renderAd(i3, containerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i3) {
        if (i3 != -42) {
            return this.f61050b.onCreateViewHolder(viewGroup, i3);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C5388R.layout.max_native_ad_recycler_view_item, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        RecyclerView.LayoutManager layoutManager = this.f61052d.getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
        viewInflate.setLayoutParams(layoutParams);
        return new MaxAdRecyclerViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f61052d = null;
        C4441hl c4441hl = this.f61053e;
        if (c4441hl != null) {
            c4441hl.m48571a();
            this.f61053e = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof MaxAdRecyclerViewHolder ? super.onFailedToRecycleView(viewHolder) : this.f61050b.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(viewHolder);
        } else {
            this.f61050b.onViewAttachedToWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(viewHolder);
        } else {
            this.f61050b.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        C4441hl c4441hl = this.f61053e;
        if (c4441hl != null) {
            c4441hl.m48574b(viewHolder.itemView);
        }
        if (!(viewHolder instanceof MaxAdRecyclerViewHolder)) {
            this.f61050b.onViewRecycled(viewHolder);
            return;
        }
        if (this.f61049a.isFilledPosition(viewHolder.getBindingAdapterPosition())) {
            ((MaxAdRecyclerViewHolder) viewHolder).getContainerView().removeAllViews();
        }
        super.onViewRecycled(viewHolder);
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.f61056h = adPositionBehavior;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z2) {
        super.setHasStableIds(z2);
        this.f61050b.unregisterAdapterDataObserver(this.f61051c);
        this.f61050b.setHasStableIds(z2);
        this.f61050b.registerAdapterDataObserver(this.f61051c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f61054f = listener;
    }

    public void setLookAhead(int i3) {
        this.f61055g = i3;
    }
}
