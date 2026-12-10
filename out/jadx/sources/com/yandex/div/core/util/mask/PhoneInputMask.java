package com.yandex.div.core.util.mask;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00052\n\u0010\u001c\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/PhoneInputMask;", "Lcom/yandex/div/core/util/mask/BaseInputMask;", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "onError", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "dynamicDestination", "A", "(I)V", "", "rawValue", "C", "(Ljava/lang/String;)Lkotlin/Unit;", "B", "(Ljava/lang/String;)Ljava/lang/String;", "newPattern", "D", "(Ljava/lang/String;)V", "newRawValue", "s", "newValue", C14170v8.h.f104147L, "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", "exception", "r", "(Ljava/lang/Exception;)V", "e", "Lkotlin/jvm/functions/Function1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PhoneInputMask extends BaseInputMask {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneInputMask(Function1 onError) {
        super(PhoneInputMaskKt.m120875b());
        Intrinsics.m151744j(onError, "onError");
        this.onError = onError;
    }

    /* JADX INFO: renamed from: A */
    private final void m120870A(int dynamicDestination) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < m120838m().size() && i4 < dynamicDestination) {
            int i5 = i3 + 1;
            if (m120838m().get(i3) instanceof BaseInputMask.MaskChar.Dynamic) {
                i4++;
            }
            i3 = i5;
        }
        m120847w(m120836k(i3));
    }

    /* JADX INFO: renamed from: B */
    private final String m120871B(String rawValue) throws JSONException {
        String strM120876c = PhoneInputMaskKt.m120876c(rawValue);
        if (Intrinsics.m151739e(strM120876c, getMaskData().getPattern())) {
            return null;
        }
        return strM120876c;
    }

    /* JADX INFO: renamed from: C */
    private final Unit m120872C(String rawValue) throws JSONException {
        String strM120871B = m120871B(rawValue);
        if (strM120871B == null) {
            return null;
        }
        m120873D(strM120871B);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: D */
    private final void m120873D(String newPattern) {
        m120849y(new BaseInputMask.MaskData(newPattern, PhoneInputMaskKt.m120874a(), getMaskData().getAlwaysVisible()), false);
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: a */
    public void mo120830a(String newValue, Integer position) throws JSONException {
        Intrinsics.m151744j(newValue, "newValue");
        TextDiff.Companion companion = TextDiff.INSTANCE;
        TextDiff textDiffM120880a = companion.m120880a(m120842q(), newValue);
        if (position != null) {
            textDiffM120880a = new TextDiff(RangesKt.m151903d(position.intValue() - textDiffM120880a.getAdded(), 0), textDiffM120880a.getAdded(), textDiffM120880a.getRemoved());
        }
        String strM120841p = m120841p();
        int iM120845t = m120845t(textDiffM120880a, newValue);
        String strM120841p2 = m120841p();
        String strM120871B = m120871B(strM120841p2);
        if (strM120871B == null) {
            m120831e(textDiffM120880a, iM120845t);
            return;
        }
        m120873D(strM120871B);
        BaseInputMask.m120828v(this, strM120841p2, 0, null, 4, null);
        TextDiff textDiffM120880a2 = companion.m120880a(strM120841p, strM120841p2);
        m120870A(textDiffM120880a2.getStart() + textDiffM120880a2.getAdded());
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: r */
    public void mo120843r(Exception exception) {
        Intrinsics.m151744j(exception, "exception");
        this.onError.invoke(exception);
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: s */
    public void mo120844s(String newRawValue) throws JSONException {
        Intrinsics.m151744j(newRawValue, "newRawValue");
        m120872C(newRawValue);
        super.mo120844s(newRawValue);
    }
}
