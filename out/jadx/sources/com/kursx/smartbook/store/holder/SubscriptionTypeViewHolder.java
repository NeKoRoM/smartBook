package com.kursx.smartbook.store.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.store.R;
import com.kursx.smartbook.store.databinding.ItemSubscriptionTypeBinding;
import com.kursx.smartbook.store.holder.SubscriptionTypeViewHolder;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/store/holder/SubscriptionTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "viewModel", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/store/vm/StoreViewModel;)V", "", "month", "", "o", "(Z)V", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", C13832nb.f102296q, "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "l", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "Lcom/kursx/smartbook/store/databinding/ItemSubscriptionTypeBinding;", "m", "Lcom/kursx/smartbook/store/databinding/ItemSubscriptionTypeBinding;", "binding", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SubscriptionTypeViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final StoreViewModel viewModel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemSubscriptionTypeBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscriptionTypeViewHolder(ViewGroup parent, StoreViewModel viewModel) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119072g, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(viewModel, "viewModel");
        this.viewModel = viewModel;
        ItemSubscriptionTypeBinding itemSubscriptionTypeBindingM109558a = ItemSubscriptionTypeBinding.m109558a(this.itemView);
        Intrinsics.m151743i(itemSubscriptionTypeBindingM109558a, "bind(...)");
        this.binding = itemSubscriptionTypeBindingM109558a;
        itemSubscriptionTypeBindingM109558a.f119370b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: a1.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                SubscriptionTypeViewHolder.m109571j(this.f1364a, compoundButton, z2);
            }
        });
        itemSubscriptionTypeBindingM109558a.f119376h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: a1.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                SubscriptionTypeViewHolder.m109572k(this.f1365a, compoundButton, z2);
            }
        });
        itemSubscriptionTypeBindingM109558a.f119375g.setOnClickListener(new View.OnClickListener() { // from class: a1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscriptionTypeViewHolder.m109573l(this.f1366b, view);
            }
        });
        itemSubscriptionTypeBindingM109558a.f119379k.setOnClickListener(new View.OnClickListener() { // from class: a1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscriptionTypeViewHolder.m109574m(this.f1367b, view);
            }
        });
        TextView textView = itemSubscriptionTypeBindingM109558a.f119371c;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(viewModel.m109608K())}, 1));
        Intrinsics.m151743i(str, "format(...)");
        textView.setText("-" + str + "%");
        m109575o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m109571j(SubscriptionTypeViewHolder subscriptionTypeViewHolder, CompoundButton compoundButton, boolean z2) {
        subscriptionTypeViewHolder.binding.f119376h.setChecked(!z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m109572k(SubscriptionTypeViewHolder subscriptionTypeViewHolder, CompoundButton compoundButton, boolean z2) {
        subscriptionTypeViewHolder.m109575o(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m109573l(SubscriptionTypeViewHolder subscriptionTypeViewHolder, View view) {
        subscriptionTypeViewHolder.binding.f119370b.setChecked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m109574m(SubscriptionTypeViewHolder subscriptionTypeViewHolder, View view) {
        subscriptionTypeViewHolder.binding.f119376h.setChecked(true);
    }

    /* JADX INFO: renamed from: o */
    private final void m109575o(boolean month) {
        this.binding.f119370b.setChecked(!month);
        this.binding.f119376h.setChecked(month);
        this.viewModel.getIsAnnualSubscription().setValue(Boolean.valueOf(!month));
        if (month) {
            this.binding.f119379k.setBackgroundResource(R.drawable.f119034c);
            this.binding.f119375g.setBackground(null);
        } else {
            this.binding.f119379k.setBackground(null);
            this.binding.f119375g.setBackgroundResource(R.drawable.f119033b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x014d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX INFO: renamed from: n */
    public final void m109576n(PurchasesChecker purchasesChecker) {
        boolean z2;
        UserDto userDto;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        boolean z4;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        final Product product = Product.SUBSCRIPTION;
        final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
        String str = "email";
        boolean z5 = true;
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.holder.SubscriptionTypeViewHolder$bind$$inlined$hasMonthSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto2 = (UserDto) profile.getUser().getValue();
            if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product.mo108386d())) {
                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto4 = (UserDto) profile.getUser().getValue();
                        if (userDto4 == null || (email2 = userDto4.getEmail()) == null) {
                            email2 = "email";
                        }
                        LoggerKt.m108355b(e3, email2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (z4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            this.binding.f119378j.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117919y5));
        } else {
            this.binding.f119378j.setText(this.viewModel.m109612P(Product.SUBSCRIPTION));
        }
        final Product product2 = Product.YEAR_SUBSCRIPTION;
        final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.holder.SubscriptionTypeViewHolder$bind$$inlined$hasYearSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            final Product product3 = Product.YEAR_SUBSCRIPTION_1;
            final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.holder.SubscriptionTypeViewHolder$bind$$inlined$hasYearSubscription$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product2.mo108386d())) {
                    userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                            if (userDto6 != null && (email = userDto6.getEmail()) != null) {
                                str = email;
                            }
                            LoggerKt.m108355b(e4, str);
                            zAfter = false;
                        }
                    }
                    if (zAfter) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product3.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null) {
                            zAfter = false;
                        } else {
                            zAfter = false;
                        }
                        if (zAfter) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                }
                if (!z3) {
                    z5 = false;
                }
            }
        }
        if (!z5) {
            this.binding.f119373e.setText(this.viewModel.m109612P(Product.YEAR_SUBSCRIPTION));
            return;
        }
        this.binding.f119375g.setEnabled(false);
        this.binding.f119379k.setEnabled(false);
        this.binding.f119376h.setEnabled(false);
        this.binding.f119370b.setEnabled(false);
        TextView annualDiscount = this.binding.f119371c;
        Intrinsics.m151743i(annualDiscount, "annualDiscount");
        ViewExtensionsKt.m108795p(annualDiscount);
        this.binding.f119373e.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117919y5));
        this.binding.f119375g.setBackgroundResource(R.drawable.f119033b);
        this.binding.f119379k.setBackground(null);
    }
}
