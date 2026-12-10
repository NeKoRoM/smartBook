package ru.yoomoney.sdk.kassa.payments.utils;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.contract.C27098c0;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.j */
/* JADX INFO: loaded from: classes12.dex */
public final class C27875j extends ClickableSpan {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f194150b;

    public C27875j(C27098c0 c27098c0) {
        this.f194150b = c27098c0;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.m151744j(widget, "widget");
        this.f194150b.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.m151744j(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor());
        ds.setUnderlineText(false);
    }
}
