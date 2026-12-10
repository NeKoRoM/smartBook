package p000a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: a.g2 */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C0068g2 extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: j */
    public final List f416j;

    /* JADX INFO: renamed from: a.g2$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        public final AppCompatImageView f417l;

        /* JADX INFO: renamed from: m */
        public final AppCompatImageView f418m;

        /* JADX INFO: renamed from: n */
        public final AppCompatTextView f419n;

        /* JADX INFO: renamed from: o */
        public final AppCompatTextView f420o;

        /* JADX INFO: renamed from: p */
        public final AppCompatImageView f421p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View itemView) {
            super(itemView);
            Intrinsics.m151744j(itemView, "itemView");
            this.f417l = (AppCompatImageView) itemView.findViewById(R.id.f191242D0);
            this.f418m = (AppCompatImageView) itemView.findViewById(R.id.f191239C0);
            this.f419n = (AppCompatTextView) itemView.findViewById(R.id.f191272N0);
            this.f420o = (AppCompatTextView) itemView.findViewById(R.id.f191248F0);
            this.f421p = (AppCompatImageView) itemView.findViewById(R.id.f191332f1);
            itemView.getResources();
        }
    }

    public C0068g2(List payments) {
        Intrinsics.m151744j(payments, "payments");
        this.f416j = payments;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f416j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        a holder = (a) viewHolder;
        Intrinsics.m151744j(holder, "holder");
        C0235x.a aVar = (C0235x.a) this.f416j.get(i3);
        AppCompatTextView appCompatTextView = holder.f419n;
        InterfaceC0153o7 interfaceC0153o7 = aVar.f1244a;
        Context context = holder.itemView.getContext();
        Intrinsics.m151743i(context, "itemView.context");
        appCompatTextView.setText(C0253y7.m157b(interfaceC0153o7, context));
        AppCompatTextView actvAmount = holder.f420o;
        Intrinsics.m151743i(actvAmount, "actvAmount");
        long j3 = aVar.f1245b;
        int i4 = R.string.f191542w;
        String str = aVar.f1246c;
        Intrinsics.m151744j(actvAmount, "<this>");
        Context context2 = actvAmount.getContext();
        String strM14a = C0004a2.m14a(j3);
        if (str == null) {
            str = "";
        }
        actvAmount.setText(context2.getString(i4, strM14a, str));
        if (aVar.f1247d) {
            AppCompatTextView actvWriteOffDate = holder.f419n;
            Intrinsics.m151743i(actvWriteOffDate, "actvWriteOffDate");
            int i5 = R.style.f191551b;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 23) {
                actvWriteOffDate.setTextAppearance(i5);
            } else {
                actvWriteOffDate.setTextAppearance(actvWriteOffDate.getContext(), i5);
            }
            actvWriteOffDate.setTextSize(0, actvWriteOffDate.getResources().getDimension(R.dimen.f191142a));
            actvWriteOffDate.setTypeface(actvWriteOffDate.getTypeface(), 1);
            AppCompatTextView actvAmount2 = holder.f420o;
            Intrinsics.m151743i(actvAmount2, "actvAmount");
            int i7 = R.style.f191551b;
            if (i6 >= 23) {
                actvAmount2.setTextAppearance(i7);
            } else {
                actvAmount2.setTextAppearance(actvAmount2.getContext(), i7);
            }
            actvAmount2.setTextSize(0, actvAmount2.getResources().getDimension(R.dimen.f191142a));
            actvAmount2.setTypeface(actvAmount2.getTypeface(), 1);
            AppCompatImageView appCompatImageView = holder.f418m;
            View itemView = holder.itemView;
            Intrinsics.m151743i(itemView, "itemView");
            int i8 = R.color.f191139k;
            Intrinsics.m151744j(itemView, "<this>");
            appCompatImageView.setImageTintList(ColorStateList.valueOf(ResourcesCompat.m27011d(itemView.getResources(), i8, null)));
            AppCompatImageView acivBulletBackground = holder.f417l;
            Intrinsics.m151743i(acivBulletBackground, "acivBulletBackground");
            acivBulletBackground.setVisibility(!aVar.f1248e ? 0 : 8);
        }
        AppCompatImageView divider = holder.f421p;
        Intrinsics.m151743i(divider, "divider");
        divider.setVisibility(aVar.f1248e ? 4 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f191436r, parent, false);
        Intrinsics.m151743i(viewInflate, "from(parent.context)\n   …ents_item, parent, false)");
        return new a(viewInflate);
    }
}
