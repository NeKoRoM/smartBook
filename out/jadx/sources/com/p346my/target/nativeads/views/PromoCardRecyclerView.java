package com.p346my.target.nativeads.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17727bb;
import com.p346my.target.C17881ka;
import com.p346my.target.C17954o2;
import com.p346my.target.C17995q9;
import com.p346my.target.C18002r0;
import com.p346my.target.InterfaceC17828h8;
import com.p346my.target.InterfaceC18026s7;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.banners.NativePromoCard;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PromoCardRecyclerView extends RecyclerView implements InterfaceC17828h8, PromoCardSnapHelper.CardRecyclerScrollState {
    private static final int DEFAULT_CARD_SPACING = 16;
    private static final float MIN_CARD_VISIBILITY = 50.0f;

    @NonNull
    private final CardAdapterListener cardClickListener;
    private int displayedCardNum;

    @NonNull
    private final C18002r0 layoutManager;
    private boolean moving;

    @Nullable
    private InterfaceC17828h8.a onPromoCardSliderListener;

    @Nullable
    private PromoCardAdapter promoCardAdapter;
    boolean reachedEnd;
    boolean reachedStart;

    @NonNull
    private final PromoCardSnapHelper snapHelper;

    /* JADX INFO: loaded from: classes5.dex */
    public interface CardAdapterListener extends InterfaceC18026s7 {
        @Override // com.p346my.target.InterfaceC18026s7
        /* synthetic */ void onBannerClick(View view, int i3);

        void onCardRender(int i3);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class PromoCard extends PromoCardView.Card {

        @NonNull
        private final NativePromoCard card;

        public PromoCard(@NonNull NativePromoCard nativePromoCard) {
            this.card = nativePromoCard;
        }

        @Override // com.my.target.nativeads.views.PromoCardView.Card
        @Nullable
        public String getCtaButtonText() {
            return this.card.getCtaText();
        }

        @Override // com.my.target.nativeads.views.PromoCardView.Card
        @Nullable
        public String getDescription() {
            return this.card.getDescription();
        }

        @Override // com.my.target.nativeads.views.PromoCardView.Card
        @Nullable
        public String getDiscountText() {
            return this.card.getDiscount();
        }

        @Override // com.my.target.nativeads.views.PromoCardView.Card
        @Nullable
        public String getTitle() {
            return this.card.getTitle();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class PromoCardAdapter extends RecyclerView.Adapter<PromoCardViewHolder> {

        @Nullable
        private CardAdapterListener cardAdapterListener;

        @NonNull
        private final List<PromoCardView.Card> viewCards = new ArrayList();

        @NonNull
        private final List<NativePromoCard> nativePromoCards = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(View view) {
            this.cardAdapterListener.onBannerClick(view, 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$1(View view) {
            this.cardAdapterListener.onBannerClick(view, 2);
        }

        private void setBannerToView(@NonNull NativePromoCard nativePromoCard, @NonNull PromoCardView promoCardView, @NonNull PromoCardView.Card card) {
            if (nativePromoCard.getImage() != null) {
                promoCardView.getMediaAdView().setPlaceHolderDimension(nativePromoCard.getImage().getWidth(), nativePromoCard.getImage().getHeight());
                if (nativePromoCard.getImage().getData() != null) {
                    promoCardView.getMediaAdView().getImageView().setImageBitmap(nativePromoCard.getImage().getData());
                } else {
                    C17954o2.m117514b(nativePromoCard.getImage(), promoCardView.getMediaAdView().getImageView());
                }
            }
            promoCardView.setCard(card);
        }

        public void dispose() {
            this.cardAdapterListener = null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.viewCards.size();
        }

        @NonNull
        public List<NativePromoCard> getNativePromoCards() {
            return this.nativePromoCards;
        }

        @NonNull
        public abstract PromoCardView getPromoCardView();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull PromoCardViewHolder promoCardViewHolder, int i3) {
            PromoCardView promoCardView = promoCardViewHolder.getPromoCardView();
            if (i3 < this.viewCards.size()) {
                setBannerToView(this.nativePromoCards.get(i3), promoCardView, this.viewCards.get(i3));
                CardAdapterListener cardAdapterListener = this.cardAdapterListener;
                if (cardAdapterListener != null) {
                    cardAdapterListener.onCardRender(i3);
                }
            }
            promoCardView.getView().setContentDescription("card_" + i3);
            promoCardView.getView().setOnClickListener(new View.OnClickListener() { // from class: com.my.target.nativeads.views.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f128674b.lambda$onBindViewHolder$0(view);
                }
            });
            promoCardView.setCtaOnClickListener(new View.OnClickListener() { // from class: com.my.target.nativeads.views.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f128675b.lambda$onBindViewHolder$1(view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public PromoCardViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i3) {
            return new PromoCardViewHolder(getPromoCardView());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(@NonNull PromoCardViewHolder promoCardViewHolder) {
            NativePromoCard nativePromoCard;
            ImageData image;
            int layoutPosition = promoCardViewHolder.getLayoutPosition();
            PromoCardView promoCardView = promoCardViewHolder.getPromoCardView();
            C17995q9 c17995q9 = (C17995q9) promoCardView.getMediaAdView().getImageView();
            c17995q9.setImageData(null);
            if (layoutPosition > 0 && layoutPosition < this.nativePromoCards.size() && (nativePromoCard = this.nativePromoCards.get(layoutPosition)) != null && (image = nativePromoCard.getImage()) != null) {
                C17954o2.m117510a(image, c17995q9);
            }
            promoCardView.getView().setOnClickListener(null);
            promoCardView.setCtaOnClickListener(null);
            super.onViewRecycled(promoCardViewHolder);
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void setCards(@NonNull List<NativePromoCard> list) {
            this.viewCards.clear();
            this.nativePromoCards.clear();
            for (NativePromoCard nativePromoCard : list) {
                this.viewCards.add(new PromoCard(nativePromoCard));
                this.nativePromoCards.add(nativePromoCard);
            }
            notifyDataSetChanged();
        }

        public void setClickListener(@Nullable CardAdapterListener cardAdapterListener) {
            this.cardAdapterListener = cardAdapterListener;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class PromoCardItemDecoration extends RecyclerView.ItemDecoration {
        private final int halfRecyclerCardSpacing;

        public PromoCardItemDecoration(int i3) {
            this.halfRecyclerCardSpacing = i3 / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (state.m40113b() == 1) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.right = this.halfRecyclerCardSpacing;
            } else {
                if (childAdapterPosition == state.m40113b() - 1) {
                    rect.left = this.halfRecyclerCardSpacing;
                    return;
                }
                int i3 = this.halfRecyclerCardSpacing;
                rect.right = i3;
                rect.left = i3;
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class PromoCardViewHolder extends RecyclerView.ViewHolder {

        @NonNull
        private final PromoCardView promoCardView;

        public PromoCardViewHolder(@NonNull PromoCardView promoCardView) {
            super(promoCardView.getView());
            promoCardView.getView().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            this.promoCardView = promoCardView;
        }

        @NonNull
        public PromoCardView getPromoCardView() {
            return this.promoCardView;
        }
    }

    public PromoCardRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public PromoCardRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromoCardRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, -1.0f, -1);
    }

    public PromoCardRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3, float f3, int i4) {
        super(context, attributeSet, i3);
        this.cardClickListener = new CardAdapterListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.1
            @Override // com.my.target.nativeads.views.PromoCardRecyclerView.CardAdapterListener, com.p346my.target.InterfaceC18026s7
            public void onBannerClick(View view, int i5) {
                PromoCardRecyclerView.this.bannerClickOnCard(view, i5);
            }

            @Override // com.my.target.nativeads.views.PromoCardRecyclerView.CardAdapterListener
            public void onCardRender(int i5) {
                PromoCardRecyclerView.this.renderCard(i5);
            }
        };
        this.displayedCardNum = -1;
        this.layoutManager = new C18002r0(f3, getContext());
        setHasFixedSize(true);
        int iM117156a = C17881ka.m117156a(i4 == -1 ? 16 : i4, context);
        PromoCardSnapHelper promoCardSnapHelper = new PromoCardSnapHelper(iM117156a, this);
        this.snapHelper = promoCardSnapHelper;
        promoCardSnapHelper.attachToRecyclerView(this);
        addItemDecoration(new PromoCardItemDecoration(iM117156a));
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i5) {
                super.onScrollStateChanged(recyclerView, i5);
                PromoCardRecyclerView promoCardRecyclerView = PromoCardRecyclerView.this;
                promoCardRecyclerView.reachedEnd = !promoCardRecyclerView.canScrollHorizontally(1);
                PromoCardRecyclerView promoCardRecyclerView2 = PromoCardRecyclerView.this;
                promoCardRecyclerView2.reachedStart = true ^ promoCardRecyclerView2.canScrollHorizontally(-1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCardChanged() {
        int iFindFirstCompletelyVisibleItemPosition = this.layoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition >= 0 && this.displayedCardNum != iFindFirstCompletelyVisibleItemPosition) {
            this.displayedCardNum = iFindFirstCompletelyVisibleItemPosition;
            if (this.onPromoCardSliderListener == null || this.layoutManager.findViewByPosition(iFindFirstCompletelyVisibleItemPosition) == null) {
                return;
            }
            this.onPromoCardSliderListener.mo116942a(new int[]{this.displayedCardNum}, getContext());
        }
    }

    public void bannerClickOnCard(View view, int i3) {
        View viewFindContainingItemView;
        if (this.moving || (viewFindContainingItemView = this.layoutManager.findContainingItemView(view)) == null) {
            return;
        }
        if (!this.layoutManager.m117712a(viewFindContainingItemView)) {
            smoothScrollBy(this.snapHelper.calculateDistanceToFinalSnap(this.layoutManager, viewFindContainingItemView)[0], 0);
            return;
        }
        int position = this.layoutManager.getPosition(viewFindContainingItemView);
        InterfaceC17828h8.a aVar = this.onPromoCardSliderListener;
        if (aVar == null || position < 0) {
            return;
        }
        aVar.mo116941a(viewFindContainingItemView, position, i3);
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void dispose() {
        PromoCardAdapter promoCardAdapter = this.promoCardAdapter;
        if (promoCardAdapter != null) {
            promoCardAdapter.dispose();
        }
    }

    @Override // com.p346my.target.InterfaceC17828h8
    @Nullable
    public Parcelable getState() {
        return this.layoutManager.onSaveInstanceState();
    }

    @Override // com.p346my.target.InterfaceC17828h8
    @NonNull
    public int[] getVisibleCardNumbers() {
        int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
            return new int[0];
        }
        if (C17727bb.m116524a(this.layoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) < MIN_CARD_VISIBILITY) {
            iFindFirstVisibleItemPosition++;
        }
        if (C17727bb.m116524a(this.layoutManager.findViewByPosition(iFindLastVisibleItemPosition)) < MIN_CARD_VISIBILITY) {
            iFindLastVisibleItemPosition--;
        }
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return new int[0];
        }
        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
            return new int[]{iFindFirstVisibleItemPosition};
        }
        int i3 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = iFindFirstVisibleItemPosition;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    @Override // com.my.target.nativeads.views.PromoCardSnapHelper.CardRecyclerScrollState
    public boolean isReachedEnd() {
        return this.reachedEnd;
    }

    @Override // com.my.target.nativeads.views.PromoCardSnapHelper.CardRecyclerScrollState
    public boolean isReachedStart() {
        return this.reachedStart;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i3) {
        super.onScrollStateChanged(i3);
        boolean z2 = i3 != 0;
        this.moving = z2;
        if (z2) {
            return;
        }
        checkCardChanged();
    }

    public void renderCard(int i3) {
        InterfaceC17828h8.a aVar = this.onPromoCardSliderListener;
        if (aVar != null) {
            aVar.mo116940a(i3, getContext());
        }
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void restoreState(@NonNull Parcelable parcelable) {
        this.layoutManager.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof PromoCardAdapter) {
            setPromoCardAdapter((PromoCardAdapter) adapter);
        } else {
            AbstractC17864ja.m117087a("PromoCardRecyclerView: You must use setPromoCardAdapter(PromoCardAdapter) method with custom CardRecyclerView");
        }
    }

    public void setPromoCardAdapter(@Nullable PromoCardAdapter promoCardAdapter) {
        if (promoCardAdapter == null) {
            return;
        }
        this.promoCardAdapter = promoCardAdapter;
        promoCardAdapter.setClickListener(this.cardClickListener);
        this.layoutManager.m117711a(new C18002r0.a() { // from class: com.my.target.nativeads.views.a
            @Override // com.p346my.target.C18002r0.a
            /* JADX INFO: renamed from: a */
            public final void mo117482a() {
                this.f128673a.checkCardChanged();
            }
        });
        setLayoutManager(this.layoutManager);
        super.swapAdapter(this.promoCardAdapter, true);
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void setPromoCardSliderListener(@Nullable InterfaceC17828h8.a aVar) {
        this.onPromoCardSliderListener = aVar;
    }
}
