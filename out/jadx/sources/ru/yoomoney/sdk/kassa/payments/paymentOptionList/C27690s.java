package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.s */
/* JADX INFO: loaded from: classes10.dex */
public final class C27690s extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j */
    public final a f193695j;

    /* JADX INFO: renamed from: k */
    public final List f193696k;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.s$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: I */
        void mo167123I(String str, int i3);

        /* JADX INFO: renamed from: a */
        void mo167130a(String str, int i3);

        /* JADX INFO: renamed from: b */
        void mo167132b(String str, int i3);
    }

    public C27690s(a paymentOptionClickListener, List paymentOptionsListItem) {
        Intrinsics.m151744j(paymentOptionClickListener, "paymentOptionClickListener");
        Intrinsics.m151744j(paymentOptionsListItem, "paymentOptionsListItem");
        this.f193695j = paymentOptionClickListener;
        this.f193696k = paymentOptionsListItem;
    }

    /* JADX INFO: renamed from: h */
    public static final void m167136h(C27690s this$0, C27678p paymentOption, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(paymentOption, "$paymentOption");
        this$0.f193695j.mo167132b(paymentOption.f193668b, paymentOption.f193667a);
    }

    /* JADX INFO: renamed from: i */
    public static final void m167137i(C27690s this$0, C27678p paymentOption, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(paymentOption, "$paymentOption");
        this$0.f193695j.mo167132b(paymentOption.f193668b, paymentOption.f193667a);
    }

    /* JADX INFO: renamed from: j */
    public static final void m167138j(C27690s this$0, C27678p paymentOption, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(paymentOption, "$paymentOption");
        this$0.f193695j.mo167130a(paymentOption.f193668b, paymentOption.f193667a);
    }

    /* JADX INFO: renamed from: k */
    public static final void m167139k(C27690s this$0, C27678p paymentOption, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(paymentOption, "$paymentOption");
        this$0.f193695j.mo167123I(paymentOption.f193668b, paymentOption.f193667a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f193696k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i3) {
        String str;
        Intrinsics.m151744j(holder, "holder");
        final C27678p c27678p = (C27678p) this.f193696k.get(i3);
        C27661k2 c27661k2 = (C27661k2) holder;
        c27661k2.f193626m = (!c27678p.f193674h || (str = c27678p.f193668b) == null || str.length() == 0) ? false : true;
        Drawable drawable = c27678p.f193670d;
        C27698u c27698u = c27661k2.f193625l;
        c27698u.getImage().setImageDrawable(drawable);
        String str2 = c27678p.f193669c;
        if (str2 != null) {
            Picasso.m119592h().m119600j(Uri.parse(str2)).m119637h(drawable).m119633d(c27698u.getImage());
        }
        c27698u.getPrimaryText().setText(c27678p.f193671e);
        c27698u.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27690s.m167136h(this.f193701b, c27678p, view);
            }
        });
        TextView secondaryText = c27698u.getSecondaryText();
        C27270k.m167010c(secondaryText, c27678p.f193672f != null);
        secondaryText.setText(c27678p.f193672f);
        c27698u.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27690s.m167137i(this.f193706b, c27678p, view);
            }
        });
        C27270k.m167010c(c27698u.getDivider(), i3 != this.f193696k.size() - 1);
        ImageView options = c27698u.getOptions();
        C27270k.m167010c(options, c27678p.f193674h);
        options.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27690s.m167138j(this.f193721b, c27678p, view);
            }
        });
        c27698u.getDelete().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.v2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27690s.m167139k(this.f193737b, c27678p, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "parent.context");
        C27698u c27698u = new C27698u(context, null, 0);
        c27698u.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new C27661k2(c27698u);
    }
}
