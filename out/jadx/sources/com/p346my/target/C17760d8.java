package com.p346my.target;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.d8 */
/* JADX INFO: loaded from: classes6.dex */
public class C17760d8 extends RecyclerView implements InterfaceC17777e8 {

    /* JADX INFO: renamed from: a */
    public final b f127985a;

    /* JADX INFO: renamed from: b */
    public final C17741c8.c f127986b;

    /* JADX INFO: renamed from: c */
    public final C17741c8 f127987c;

    /* JADX INFO: renamed from: d */
    public boolean f127988d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17828h8.a f127989e;

    /* JADX INFO: renamed from: com.my.target.d8$a */
    /* JADX INFO: loaded from: classes12.dex */
    public class a implements C17741c8.c {
        public a() {
        }

        @Override // com.p346my.target.InterfaceC18026s7
        public void onBannerClick(View view, int i3) {
            View viewFindContainingItemView;
            int position;
            C17760d8 c17760d8 = C17760d8.this;
            if (c17760d8.f127988d || !c17760d8.isClickable() || (viewFindContainingItemView = C17760d8.this.f127985a.findContainingItemView(view)) == null) {
                return;
            }
            C17760d8 c17760d9 = C17760d8.this;
            if (c17760d9.f127989e == null || (position = c17760d9.f127985a.getPosition(viewFindContainingItemView)) < 0) {
                return;
            }
            C17760d8.this.f127989e.mo116941a(viewFindContainingItemView, position, i3);
        }

        @Override // com.p346my.target.C17741c8.c
        public void onCardRender(int i3) {
            C17760d8 c17760d8 = C17760d8.this;
            InterfaceC17828h8.a aVar = c17760d8.f127989e;
            if (aVar != null) {
                aVar.mo116940a(i3, c17760d8.getContext());
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.d8$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static class b extends LinearLayoutManager {

        /* JADX INFO: renamed from: a */
        public C18002r0.a f127991a;

        /* JADX INFO: renamed from: b */
        public int f127992b;

        public b(Context context) {
            super(context, 0, false);
        }

        /* JADX INFO: renamed from: a */
        public void m116670a(int i3) {
            this.f127992b = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m116671a(C18002r0.a aVar) {
            this.f127991a = aVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void measureChildWithMargins(View view, int i3, int i4) {
            int i5;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            int width = getWidth();
            if (getHeight() <= 0 || width <= 0) {
                return;
            }
            if (getItemViewType(view) != 1) {
                if (getItemViewType(view) == 2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.f127992b;
                } else {
                    i5 = this.f127992b;
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i5;
                }
                super.measureChildWithMargins(view, i3, i4);
            }
            i5 = this.f127992b;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i5;
            super.measureChildWithMargins(view, i3, i4);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            C18002r0.a aVar = this.f127991a;
            if (aVar != null) {
                aVar.mo117482a();
            }
        }
    }

    public C17760d8(Context context) {
        this(context, null);
    }

    public C17760d8(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C17760d8(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f127986b = new a();
        b bVar = new b(context);
        this.f127985a = bVar;
        bVar.m116670a(C17881ka.m117156a(4, context));
        this.f127987c = new C17741c8(getContext());
        setHasFixedSize(true);
    }

    private void setCardLayoutManager(b bVar) {
        bVar.m116671a(new C18002r0.a() { // from class: com.my.target.rb
            @Override // com.p346my.target.C18002r0.a
            /* JADX INFO: renamed from: a */
            public final void mo117482a() {
                this.f129065a.m116669a();
            }
        });
        super.setLayoutManager(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m116669a() {
        InterfaceC17828h8.a aVar = this.f127989e;
        if (aVar != null) {
            aVar.mo116942a(getVisibleCardNumbers(), getContext());
        }
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void dispose() {
        this.f127987c.m116609a();
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public Parcelable getState() {
        return this.f127985a.onSaveInstanceState();
    }

    @Override // com.p346my.target.InterfaceC17777e8
    public View getView() {
        return this;
    }

    @Override // com.p346my.target.InterfaceC17828h8
    @NonNull
    public int[] getVisibleCardNumbers() {
        int iFindFirstVisibleItemPosition = this.f127985a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f127985a.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
            return new int[0];
        }
        if (C17727bb.m116524a(this.f127985a.findViewByPosition(iFindFirstVisibleItemPosition)) < 50.0f) {
            iFindFirstVisibleItemPosition++;
        }
        if (C17727bb.m116524a(this.f127985a.findViewByPosition(iFindLastVisibleItemPosition)) < 50.0f) {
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i3) {
        super.onScrollStateChanged(i3);
        boolean z2 = i3 != 0;
        this.f127988d = z2;
        if (z2) {
            return;
        }
        m116669a();
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void restoreState(Parcelable parcelable) {
        this.f127985a.onRestoreInstanceState(parcelable);
    }

    @Override // com.p346my.target.InterfaceC17828h8
    public void setPromoCardSliderListener(@Nullable InterfaceC17828h8.a aVar) {
        this.f127989e = aVar;
    }

    @Override // com.p346my.target.InterfaceC17777e8
    public void setupCards(@NonNull List<C17877k6> list) {
        this.f127987c.m116614a(list);
        if (isClickable()) {
            this.f127987c.m116613a(this.f127986b);
        }
        setCardLayoutManager(this.f127985a);
        swapAdapter(this.f127987c, true);
    }
}
