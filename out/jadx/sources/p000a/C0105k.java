package p000a;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: a.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C0105k extends ClickableSpan {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0000a f572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f574d;

    public C0105k(C0000a c0000a, int i3, String str) {
        this.f572b = c0000a;
        this.f573c = i3;
        this.f574d = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        EnumC0095j enumC0095j;
        Intrinsics.m151744j(widget, "widget");
        C0235x c0235x = (C0235x) this.f572b.m148Z();
        int i3 = this.f573c;
        String uri = this.f574d;
        c0235x.getClass();
        Intrinsics.m151744j(uri, "uri");
        if (i3 != 0) {
            if (i3 == 1) {
                enumC0095j = EnumC0095j.f526J;
            }
            c0235x.f1242n.setValue(new C0002a0(new C0235x.c.a(uri)));
        }
        enumC0095j = EnumC0095j.f525I;
        AbstractC0058f2.m52i(c0235x, enumC0095j);
        c0235x.f1242n.setValue(new C0002a0(new C0235x.c.a(uri)));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.m151744j(ds, "ds");
        C0000a c0000a = this.f572b;
        int i3 = R.color.f191139k;
        Intrinsics.m151744j(c0000a, "<this>");
        ds.setColor(ResourcesCompat.m27011d(c0000a.getResources(), i3, null));
        ds.setUnderlineText(false);
    }
}
