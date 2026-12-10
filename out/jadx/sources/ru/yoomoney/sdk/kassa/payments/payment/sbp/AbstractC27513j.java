package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemVectorPrimaryActionView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemVectorPrimaryDetailView;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC27513j extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l */
    public final View f193109l;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.j$a */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public static final class a extends AbstractC27513j {

        /* JADX INFO: renamed from: m */
        public final Function1 f193110m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Function1 onClickBank) {
            super(new ItemVectorPrimaryDetailView(context, null, 0, 6, null), 0);
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(onClickBank, "onClickBank");
            this.f193110m = onClickBank;
        }

        /* JADX INFO: renamed from: g */
        public static final void m167072g(a this$0, AbstractC27512i.a bankItem, View view) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(bankItem, "$bankItem");
            this$0.f193110m.invoke(bankItem.f193105c);
        }

        @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.AbstractC27513j
        /* JADX INFO: renamed from: f */
        public final void mo167071f(AbstractC27512i item) {
            Intrinsics.m151744j(item, "item");
            final AbstractC27512i.a aVar = (AbstractC27512i.a) item;
            View view = this.f193109l;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemVectorPrimaryDetailView");
            ItemVectorPrimaryDetailView itemVectorPrimaryDetailView = (ItemVectorPrimaryDetailView) view;
            itemVectorPrimaryDetailView.setTitle(aVar.f193104b);
            itemVectorPrimaryDetailView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.payment.sbp.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbstractC27513j.a.m167072g(this.f193116b, aVar, view2);
                }
            });
            View view2 = this.f193109l;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = ((ItemVectorPrimaryDetailView) this.f193109l).getContext().getResources().getDimensionPixelSize(R.dimen.f191149h);
            view2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.j$b */
    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class b extends AbstractC27513j {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(ViewGroup parent) {
            Intrinsics.m151744j(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f191443y, parent, false);
            Intrinsics.m151743i(viewInflate, "from(parent.context).inf…m_divider, parent, false)");
            super(viewInflate, 0);
        }

        @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.AbstractC27513j
        /* JADX INFO: renamed from: f */
        public final void mo167071f(AbstractC27512i item) {
            Intrinsics.m151744j(item, "item");
            View view = this.f193109l;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = this.f193109l.getContext().getResources().getDimensionPixelSize(R.dimen.f191153l);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.j$c */
    public static final class c extends AbstractC27513j {
        /* JADX WARN: Illegal instructions before constructor call */
        public c(ViewGroup parent) {
            Intrinsics.m151744j(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "parent.context");
            super(new ErrorView(context), 0);
        }

        @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.AbstractC27513j
        /* JADX INFO: renamed from: f */
        public final void mo167071f(AbstractC27512i item) {
            Intrinsics.m151744j(item, "item");
            View view = this.f193109l;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.ui.view.ErrorView");
            ErrorView errorView = (ErrorView) view;
            String string = errorView.getContext().getString(R.string.f191469D0);
            Intrinsics.m151743i(string, "context.getString(R.string.ym_title_not_found)");
            errorView.setErrorTitle(string);
            String string2 = errorView.getContext().getString(R.string.f191549z0);
            Intrinsics.m151743i(string2, "context.getString(R.stri…m_subtitle_sbp_not_found)");
            errorView.setErrorText(string2);
            Drawable drawable = ContextCompat.getDrawable(errorView.getContext(), R.drawable.f191224t0);
            if (drawable == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(drawable, "requireNotNull(ContextCo…ble.ym_search_not_found))");
            errorView.setIcon(drawable);
            ((ErrorView) this.f193109l).setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -2));
            ViewGroup.LayoutParams layoutParams = ((ErrorView) this.f193109l).getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, ((ErrorView) this.f193109l).getContext().getResources().getDimensionPixelSize(R.dimen.f191155n), 0, 0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.j$d */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class d extends AbstractC27513j {

        /* JADX INFO: renamed from: m */
        public final Function0 f193111m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, Function0 onClickSelectAnotherBank) {
            super(new ItemVectorPrimaryActionView(context, null, 0, 6, null), 0);
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(onClickSelectAnotherBank, "onClickSelectAnotherBank");
            this.f193111m = onClickSelectAnotherBank;
        }

        /* JADX INFO: renamed from: g */
        public static final void m167073g(d this$0, View view) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.f193111m.invoke();
        }

        @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.AbstractC27513j
        /* JADX INFO: renamed from: f */
        public final void mo167071f(AbstractC27512i item) {
            Intrinsics.m151744j(item, "item");
            View view = this.f193109l;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.list.item_action.ItemVectorPrimaryActionView");
            ItemVectorPrimaryActionView itemVectorPrimaryActionView = (ItemVectorPrimaryActionView) view;
            itemVectorPrimaryActionView.setTitle(((AbstractC27512i.d) item).f193108a);
            itemVectorPrimaryActionView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.payment.sbp.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbstractC27513j.d.m167073g(this.f193118b, view2);
                }
            });
            View view2 = this.f193109l;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = ((ItemVectorPrimaryActionView) this.f193109l).getContext().getResources().getDimensionPixelSize(R.dimen.f191149h);
            view2.setLayoutParams(layoutParams);
        }
    }

    public AbstractC27513j(View view) {
        super(view);
        this.f193109l = view;
    }

    public /* synthetic */ AbstractC27513j(View view, int i3) {
        this(view);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo167071f(AbstractC27512i abstractC27512i);
}
