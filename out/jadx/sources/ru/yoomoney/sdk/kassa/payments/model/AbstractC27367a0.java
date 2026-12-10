package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.a0 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC27367a0 implements Parcelable {
    private AbstractC27367a0() {
    }

    public /* synthetic */ AbstractC27367a0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Amount getCharge();

    public abstract List getConfirmationTypes();

    public abstract C27405p getFee();

    public abstract String getIcon();

    public abstract int getId();

    public abstract boolean getSavePaymentInstrument();

    public abstract boolean getSavePaymentMethodAllowed();

    public abstract String getTitle();
}
