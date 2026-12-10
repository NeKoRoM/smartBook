package com.yandex.div.core.util.mask;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR$\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/util/mask/FixedLengthInputMask;", "Lcom/yandex/div/core/util/mask/BaseInputMask;", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "initialMaskData", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "onError", "<init>", "(Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;Lkotlin/jvm/functions/Function1;)V", "exception", "r", "(Ljava/lang/Exception;)V", "e", "Lkotlin/jvm/functions/Function1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class FixedLengthInputMask extends BaseInputMask {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedLengthInputMask(BaseInputMask.MaskData initialMaskData, Function1 onError) {
        super(initialMaskData);
        Intrinsics.m151744j(initialMaskData, "initialMaskData");
        Intrinsics.m151744j(onError, "onError");
        this.onError = onError;
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: r */
    public void mo120843r(Exception exception) {
        Intrinsics.m151744j(exception, "exception");
        this.onError.invoke(exception);
    }
}
