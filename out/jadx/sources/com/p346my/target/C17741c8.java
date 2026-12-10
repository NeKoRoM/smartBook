package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.c8 */
/* JADX INFO: loaded from: classes5.dex */
public class C17741c8 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a */
    public final Context f127951a;

    /* JADX INFO: renamed from: b */
    public final List f127952b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public c f127953c;

    /* JADX INFO: renamed from: com.my.target.c8$a */
    public static class a extends FrameLayout {

        /* JADX INFO: renamed from: a */
        public int f127954a;

        /* JADX INFO: renamed from: b */
        public int f127955b;

        public a(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i3, int i4) {
            int size = View.MeasureSpec.getSize(i3);
            int size2 = View.MeasureSpec.getSize(i4);
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            if (size == 0) {
                size = this.f127954a;
            }
            if (size2 == 0) {
                size2 = this.f127955b;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    /* JADX INFO: renamed from: com.my.target.c8$b */
    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a */
        public final C17995q9 f127956a;

        /* JADX INFO: renamed from: b */
        public final FrameLayout f127957b;

        public b(FrameLayout frameLayout, C17995q9 c17995q9, FrameLayout frameLayout2) {
            super(frameLayout);
            this.f127956a = c17995q9;
            this.f127957b = frameLayout2;
        }
    }

    /* JADX INFO: renamed from: com.my.target.c8$c */
    public interface c extends InterfaceC18026s7 {
        void onCardRender(int i3);
    }

    public C17741c8(Context context) {
        this.f127951a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i3) {
        a aVar = new a(this.f127951a);
        aVar.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        C17995q9 c17995q9 = new C17995q9(this.f127951a);
        C17881ka.m117172b(c17995q9, "card_media_view");
        aVar.addView(c17995q9, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(this.f127951a);
        if (viewGroup.isClickable()) {
            C17881ka.m117161a(frameLayout, 0, 1153821432);
        }
        aVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return new b(aVar, c17995q9, frameLayout);
    }

    /* JADX INFO: renamed from: a */
    public void m116609a() {
        this.f127952b.clear();
        notifyDataSetChanged();
        this.f127953c = null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116610a(View view) {
        this.f127953c.onBannerClick(view, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(b bVar) {
        int adapterPosition = bVar.getAdapterPosition();
        C17877k6 c17877k6 = (adapterPosition <= 0 || adapterPosition >= this.f127952b.size()) ? null : (C17877k6) this.f127952b.get(adapterPosition);
        bVar.f127956a.setImageData(null);
        ImageData image = c17877k6 != null ? c17877k6.getImage() : null;
        if (image != null) {
            C17954o2.m117510a(image, bVar.f127956a);
        }
        bVar.f127957b.setOnClickListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i3) {
        c cVar = this.f127953c;
        if (cVar != null) {
            cVar.onCardRender(i3);
        }
        C17877k6 c17877k6 = i3 < this.f127952b.size() ? (C17877k6) this.f127952b.get(i3) : null;
        ImageData image = c17877k6 != null ? c17877k6.getImage() : null;
        if (image != null) {
            bVar.f127956a.setPlaceholderDimensions(image.getWidth(), image.getHeight());
            Bitmap bitmap = image.getBitmap();
            if (bitmap != null) {
                bVar.f127956a.setImageBitmap(bitmap);
            } else {
                C17954o2.m117514b(image, bVar.f127956a);
            }
        }
        bVar.f127956a.setContentDescription("card_" + i3);
        bVar.f127957b.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.nb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128676b.m116610a(view);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m116613a(c cVar) {
        this.f127953c = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m116614a(List list) {
        this.f127952b.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f127952b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i3) {
        if (i3 == 0) {
            return 1;
        }
        return i3 == this.f127952b.size() - 1 ? 2 : 0;
    }
}
