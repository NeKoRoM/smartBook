package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.RaffleHolder;
import com.kursx.smartbook.home.databinding.ItemRaffleBinding;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/RaffleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClickLink", "onClickButton", "onClickClose", "onClickNotShowAgain", "<init>", "(Lcom/kursx/smartbook/shared/PurchasesChecker;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "item", C13832nb.f102296q, "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;)V", "l", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/home/databinding/ItemRaffleBinding;", "m", "Lcom/kursx/smartbook/home/databinding/ItemRaffleBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RaffleHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemRaffleBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RaffleHolder(PurchasesChecker purchasesChecker, ViewGroup parent, final Function1 onClickLink, final Function1 onClickButton, final Function1 onClickClose, final Function1 onClickNotShowAgain) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109780k));
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClickLink, "onClickLink");
        Intrinsics.m151744j(onClickButton, "onClickButton");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        Intrinsics.m151744j(onClickNotShowAgain, "onClickNotShowAgain");
        this.purchasesChecker = purchasesChecker;
        ItemRaffleBinding itemRaffleBindingM103264a = ItemRaffleBinding.m103264a(this.itemView);
        Intrinsics.m151743i(itemRaffleBindingM103264a, "bind(...)");
        this.binding = itemRaffleBindingM103264a;
        itemRaffleBindingM103264a.f110000c.setOnClickListener(new View.OnClickListener() { // from class: n0.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaffleHolder.m103227j(this.f183504b, onClickClose, view);
            }
        });
        itemRaffleBindingM103264a.f110002e.setOnClickListener(new View.OnClickListener() { // from class: n0.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaffleHolder.m103228k(onClickNotShowAgain, this, view);
            }
        });
        itemRaffleBindingM103264a.getRoot().setOnClickListener(new View.OnClickListener() { // from class: n0.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaffleHolder.m103229l(onClickLink, this, view);
            }
        });
        itemRaffleBindingM103264a.f109999b.setOnClickListener(new View.OnClickListener() { // from class: n0.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RaffleHolder.m103230m(this.f183510b, onClickButton, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m103227j(RaffleHolder raffleHolder, Function1 function1, View view) {
        Group visible = raffleHolder.binding.f110006i;
        Intrinsics.m151743i(visible, "visible");
        ViewExtensionsKt.m108795p(visible);
        TextView dontShowAgain = raffleHolder.binding.f110002e;
        Intrinsics.m151743i(dontShowAgain, "dontShowAgain");
        ViewExtensionsKt.m108797r(dontShowAgain);
        Integer numM108801v = ViewExtensionsKt.m108801v(raffleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m103228k(Function1 function1, RaffleHolder raffleHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(raffleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m103229l(Function1 function1, RaffleHolder raffleHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(raffleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m103230m(RaffleHolder raffleHolder, Function1 function1, View view) {
        Button button = raffleHolder.binding.f109999b;
        Intrinsics.m151743i(button, "button");
        ViewExtensionsKt.m108795p(button);
        TextView link = raffleHolder.binding.f110003f;
        Intrinsics.m151743i(link, "link");
        ViewExtensionsKt.m108795p(link);
        ProgressBar progress = raffleHolder.binding.f110004g;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        Integer numM108801v = ViewExtensionsKt.m108801v(raffleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x016c  */
    /* JADX INFO: renamed from: n */
    public final void m103231n(HomeAdapterItem.Raffle item) {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(item, "item");
        ProgressBar progress = this.binding.f110004g;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108795p(progress);
        Button button = this.binding.f109999b;
        Intrinsics.m151743i(button, "button");
        ViewExtensionsKt.m108797r(button);
        this.binding.f110005h.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117928z5) + " " + item.getDto().getName());
        if (item.getDto().getWinner() != null) {
            this.binding.f110001d.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117474B5) + " " + item.getDto().getWinner());
        } else if (item.getDto().getParticipation()) {
            this.binding.f110001d.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117722c8) + " " + ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117802l5) + " " + item.getDto().getParticipants());
        } else {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z2 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.adapter.holder.RaffleHolder$bind$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.adapter.holder.RaffleHolder$bind$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.adapter.holder.RaffleHolder$bind$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.adapter.holder.RaffleHolder$bind$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (z2) {
                this.binding.f110001d.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117802l5) + " " + item.getDto().getParticipants());
            } else {
                this.binding.f110001d.setText(ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117492D5) + " " + ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117802l5) + " " + item.getDto().getParticipants());
            }
        }
        this.binding.getRoot().setClickable(item.getDto().getLink().length() > 0);
        TextView link = this.binding.f110003f;
        Intrinsics.m151743i(link, "link");
        link.setVisibility(item.getDto().getLink().length() > 0 ? 0 : 8);
        if (item.getDto().getWinner() != null || item.getDto().getParticipation()) {
            this.binding.f109999b.getLayoutParams().height = 0;
        } else {
            this.binding.f109999b.getLayoutParams().height = -2;
        }
    }
}
