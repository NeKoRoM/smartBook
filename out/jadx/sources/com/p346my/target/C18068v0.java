package com.p346my.target;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.p346my.target.common.NavigationType;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.views.StarsRatingView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.v0 */
/* JADX INFO: loaded from: classes6.dex */
public class C18068v0 extends RecyclerView {

    /* JADX INFO: renamed from: a */
    public final C18052u0 f129302a;

    /* JADX INFO: renamed from: b */
    public final LinearSnapHelper f129303b;

    /* JADX INFO: renamed from: c */
    public List f129304c;

    /* JADX INFO: renamed from: d */
    public ViewOnTouchListenerC18084w0.b f129305d;

    /* JADX INFO: renamed from: e */
    public final View.OnClickListener f129306e;

    /* JADX INFO: renamed from: f */
    public boolean f129307f;

    /* JADX INFO: renamed from: g */
    public boolean f129308g;

    /* JADX INFO: renamed from: h */
    public final View.OnClickListener f129309h;

    /* JADX INFO: renamed from: com.my.target.v0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            List list;
            ViewParent parent = view.getParent();
            while (parent != 0 && !(parent instanceof ViewOnTouchListenerC17952o0)) {
                parent = parent.getParent();
            }
            C18068v0 c18068v0 = C18068v0.this;
            ViewOnTouchListenerC18084w0.b bVar = c18068v0.f129305d;
            if (bVar == null || (list = c18068v0.f129304c) == null || parent == 0) {
                return;
            }
            bVar.mo116915a((C18039t3) list.get(c18068v0.getCardLayoutManager().getPosition((View) parent)), 2);
        }
    }

    /* JADX INFO: renamed from: com.my.target.v0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View viewFindContainingItemView;
            C18068v0 c18068v0;
            ViewOnTouchListenerC18084w0.b bVar;
            List list;
            C18068v0 c18068v1 = C18068v0.this;
            if (c18068v1.f129307f || (viewFindContainingItemView = c18068v1.getCardLayoutManager().findContainingItemView(view)) == null) {
                return;
            }
            if (!C18068v0.this.getCardLayoutManager().m117995a(viewFindContainingItemView)) {
                C18068v0 c18068v2 = C18068v0.this;
                if (!c18068v2.f129308g) {
                    c18068v2.m118050a(viewFindContainingItemView);
                    return;
                }
            }
            if (!view.isClickable() || (bVar = (c18068v0 = C18068v0.this).f129305d) == null || (list = c18068v0.f129304c) == null) {
                return;
            }
            bVar.mo116915a((C18039t3) list.get(c18068v0.getCardLayoutManager().getPosition(viewFindContainingItemView)), 1);
        }
    }

    /* JADX INFO: renamed from: com.my.target.v0$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static class c extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a */
        public final Context f129312a;

        /* JADX INFO: renamed from: b */
        public final List f129313b;

        /* JADX INFO: renamed from: c */
        public final List f129314c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final boolean f129315d;

        /* JADX INFO: renamed from: e */
        public View.OnClickListener f129316e;

        /* JADX INFO: renamed from: f */
        public View.OnClickListener f129317f;

        public c(List list, Context context) {
            this.f129313b = list;
            this.f129312a = context;
            this.f129315d = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup viewGroup, int i3) {
            return new d(new ViewOnTouchListenerC17952o0(this.f129315d, this.f129312a));
        }

        /* JADX INFO: renamed from: a */
        public List m118054a() {
            return this.f129313b;
        }

        /* JADX INFO: renamed from: a */
        public void m118055a(View.OnClickListener onClickListener) {
            this.f129316e = onClickListener;
        }

        /* JADX INFO: renamed from: a */
        public final void m118056a(C18039t3 c18039t3, ViewOnTouchListenerC17952o0 viewOnTouchListenerC17952o0) {
            ImageData image = c18039t3.getImage();
            if (image != null) {
                C17995q9 smartImageView = viewOnTouchListenerC17952o0.getSmartImageView();
                smartImageView.setPlaceholderDimensions(image.getWidth(), image.getHeight());
                C17954o2.m117514b(image, smartImageView);
            }
            viewOnTouchListenerC17952o0.getTitleTextView().setText(c18039t3.getTitle());
            viewOnTouchListenerC17952o0.getDescriptionTextView().setText(c18039t3.getDescription());
            viewOnTouchListenerC17952o0.getCtaButtonView().setText(c18039t3.getCtaText());
            TextView domainTextView = viewOnTouchListenerC17952o0.getDomainTextView();
            String domain = c18039t3.getDomain();
            StarsRatingView ratingView = viewOnTouchListenerC17952o0.getRatingView();
            if (NavigationType.WEB.equals(c18039t3.getNavigationType())) {
                ratingView.setVisibility(8);
                domainTextView.setVisibility(0);
                domainTextView.setText(domain);
                return;
            }
            domainTextView.setVisibility(8);
            float rating = c18039t3.getRating();
            if (rating <= 0.0f) {
                ratingView.setVisibility(8);
            } else {
                ratingView.setVisibility(0);
                ratingView.setRating(rating);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(d dVar) {
            dVar.m118060a().m117492a(null, null, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d dVar, int i3) {
            ViewOnTouchListenerC17952o0 viewOnTouchListenerC17952o0M118060a = dVar.m118060a();
            C18039t3 c18039t3 = (C18039t3) m118054a().get(i3);
            if (!this.f129314c.contains(c18039t3)) {
                this.f129314c.add(c18039t3);
                C17779ea.m116730a(c18039t3.getStatHolder().m116690b("render"), dVar.itemView.getContext());
            }
            m118056a(c18039t3, viewOnTouchListenerC17952o0M118060a);
            viewOnTouchListenerC17952o0M118060a.m117492a(this.f129316e, c18039t3.getClickArea(), this.f129317f);
        }

        /* JADX INFO: renamed from: b */
        public void m118059b(View.OnClickListener onClickListener) {
            this.f129317f = onClickListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return m118054a().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i3) {
            if (i3 == 0) {
                return 1;
            }
            return i3 == getItemCount() - 1 ? 2 : 0;
        }
    }

    /* JADX INFO: renamed from: com.my.target.v0$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a */
        public final ViewOnTouchListenerC17952o0 f129318a;

        public d(ViewOnTouchListenerC17952o0 viewOnTouchListenerC17952o0) {
            super(viewOnTouchListenerC17952o0);
            this.f129318a = viewOnTouchListenerC17952o0;
        }

        /* JADX INFO: renamed from: a */
        public ViewOnTouchListenerC17952o0 m118060a() {
            return this.f129318a;
        }
    }

    public C18068v0(Context context) {
        this(context, null);
    }

    public C18068v0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C18068v0(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f129306e = new a();
        this.f129309h = new b();
        setOverScrollMode(2);
        this.f129302a = new C18052u0(context);
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        this.f129303b = linearSnapHelper;
        linearSnapHelper.attachToRecyclerView(this);
    }

    @NonNull
    private List<C18039t3> getVisibleCards() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        ArrayList arrayList = new ArrayList();
        if (this.f129304c != null && (iFindFirstCompletelyVisibleItemPosition = getCardLayoutManager().findFirstCompletelyVisibleItemPosition()) <= (iFindLastCompletelyVisibleItemPosition = getCardLayoutManager().findLastCompletelyVisibleItemPosition()) && iFindFirstCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition < this.f129304c.size()) {
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                arrayList.add((C18039t3) this.f129304c.get(iFindFirstCompletelyVisibleItemPosition));
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    private void setCardLayoutManager(@NonNull C18052u0 c18052u0) {
        c18052u0.m117994a(new C18052u0.a() { // from class: com.my.target.ve
            @Override // com.p346my.target.C18052u0.a
            /* JADX INFO: renamed from: a */
            public final void mo117996a() {
                this.f129373a.m118049a();
            }
        });
        super.setLayoutManager(c18052u0);
    }

    /* JADX INFO: renamed from: a */
    public final void m118049a() {
        ViewOnTouchListenerC18084w0.b bVar = this.f129305d;
        if (bVar != null) {
            bVar.mo116916a(getVisibleCards());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118050a(View view) {
        int[] iArrCalculateDistanceToFinalSnap = this.f129303b.calculateDistanceToFinalSnap(getCardLayoutManager(), view);
        if (iArrCalculateDistanceToFinalSnap != null) {
            smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118051a(List list) {
        c cVar = new c(list, getContext());
        this.f129304c = list;
        cVar.m118055a(this.f129309h);
        cVar.m118059b(this.f129306e);
        setCardLayoutManager(this.f129302a);
        setAdapter(cVar);
    }

    /* JADX INFO: renamed from: a */
    public void m118052a(boolean z2) {
        if (z2) {
            this.f129303b.attachToRecyclerView(this);
        } else {
            this.f129303b.attachToRecyclerView(null);
        }
    }

    @VisibleForTesting
    public C18052u0 getCardLayoutManager() {
        return this.f129302a;
    }

    @NonNull
    @VisibleForTesting
    public LinearSnapHelper getSnapHelper() {
        return this.f129303b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (i5 > i6) {
            this.f129308g = true;
        }
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i3) {
        super.onScrollStateChanged(i3);
        boolean z2 = i3 != 0;
        this.f129307f = z2;
        if (z2) {
            return;
        }
        m118049a();
    }

    public void setCarouselListener(@Nullable ViewOnTouchListenerC18084w0.b bVar) {
        this.f129305d = bVar;
    }

    public void setSideSlidesMargins(int i3) {
        getCardLayoutManager().m117993a(i3);
    }
}
