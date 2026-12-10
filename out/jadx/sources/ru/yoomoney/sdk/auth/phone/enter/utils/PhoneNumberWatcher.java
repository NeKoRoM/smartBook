package ru.yoomoney.sdk.auth.phone.enter.utils;

import android.text.Editable;
import android.widget.EditText;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.utils.PhoneUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/utils/PhoneNumberWatcher;", "Lru/yoomoney/sdk/auth/phone/enter/utils/PhoneNumberDetectionWatcher;", "editText", "Landroid/widget/EditText;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "", "prefix", "", TtmlNode.TAG_REGION, "(Landroid/widget/EditText;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;)V", "prevValid", "prevValidNumber", "afterTextChanged", "editable", "Landroid/text/Editable;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneNumberWatcher extends PhoneNumberDetectionWatcher {

    @NotNull
    private final Function1<Boolean, Unit> listener;

    @NotNull
    private final String prefix;
    private boolean prevValid;

    @Nullable
    private String prevValidNumber;

    @NotNull
    private final String region;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhoneNumberWatcher(@NotNull EditText editText, @NotNull Function1<? super Boolean, Unit> listener, @NotNull String prefix, @NotNull String region) {
        super(editText, region);
        Intrinsics.m151744j(editText, "editText");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(region, "region");
        this.listener = listener;
        this.prefix = prefix;
        this.region = region;
    }

    @Override // ru.yoomoney.sdk.auth.phone.enter.utils.PhoneNumberDetectionWatcher, android.text.TextWatcher
    public void afterTextChanged(@Nullable Editable editable) {
        if (editable == null) {
            return;
        }
        boolean z2 = false;
        if (!StringsKt.m157971R(editable.toString(), this.prefix, false, 2, null)) {
            editable.replace(0, editable.length(), this.prefix);
            return;
        }
        super.afterTextChanged(editable);
        String string = editable.toString();
        try {
            if (PhoneUtilsKt.getPhoneUtil().m87552K(PhoneUtilsKt.getPhoneUtil().m87559Y(string, this.region)) == PhoneNumberUtil.ValidationResult.IS_POSSIBLE) {
                z2 = true;
            }
        } catch (Exception unused) {
        }
        if (this.prevValid != z2 || (z2 && !Intrinsics.m151739e(string, this.prevValidNumber))) {
            this.listener.invoke(Boolean.valueOf(z2));
            this.prevValid = z2;
            if (z2) {
                this.prevValidNumber = string;
            }
        }
    }
}
