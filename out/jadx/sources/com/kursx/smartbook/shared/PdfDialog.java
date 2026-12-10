package com.kursx.smartbook.shared;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/shared/PdfDialog;", "", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Landroid/content/Context;", "context", "", "title", "", "positiveButton", "Lkotlin/Function0;", "", "onPositive", "g", "(Landroid/content/Context;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "a", "Lcom/kursx/smartbook/shared/routing/Router;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PdfDialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public PdfDialog(Router router, AnalyticsImpl analytics) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(analytics, "analytics");
        this.router = router;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m108373h(PdfDialog pdfDialog, Context context, String str, int i3, Function0 function0, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            function0 = null;
        }
        pdfDialog.m108380g(context, str, i3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m108374i(PdfDialog pdfDialog, View view) {
        Router.DefaultImpls.m108933b(pdfDialog.router, "https://www.zamzar.com/convert/pdf-to-epub", null, 2, null);
        pdfDialog.analytics.mo101014a("PDF_CONVERTER", TuplesKt.m150704a("site", "zamzar"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m108375j(PdfDialog pdfDialog, View view) {
        Router.DefaultImpls.m108933b(pdfDialog.router, "https://cloudconvert.com/pdf-to-epub", null, 2, null);
        pdfDialog.analytics.mo101014a("PDF_CONVERTER", TuplesKt.m150704a("site", "cloudconvert"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m108376k(PdfDialog pdfDialog, View view) {
        Router.DefaultImpls.m108933b(pdfDialog.router, "https://convertio.co/pdf-epub/", null, 2, null);
        pdfDialog.analytics.mo101014a("PDF_CONVERTER", TuplesKt.m150704a("site", "convertio"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m108377l(PdfDialog pdfDialog, View view) {
        Router.DefaultImpls.m108933b(pdfDialog.router, "https://tools.pdf24.org/en/pdf-to-epub", null, 2, null);
        pdfDialog.analytics.mo101014a("PDF_CONVERTER", TuplesKt.m150704a("site", "pdf24"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m108378m(PdfDialog pdfDialog, View view) {
        Router.DefaultImpls.m108933b(pdfDialog.router, "https://ebook.online-convert.com/convert-to-epub", null, 2, null);
        pdfDialog.analytics.mo101014a("PDF_CONVERTER", TuplesKt.m150704a("site", "ebookOnlineConvert"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m108379n(Function0 function0, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public final void m108380g(Context context, String title, int positiveButton, final Function0 onPositive) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(title, "title");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f117446e, (ViewGroup) null, false);
        View viewFindViewById = viewInflate.findViewById(R.id.f117441y);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f117424h);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f117425i);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.f117432p);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.f117427k);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById5;
        TextView[] textViewArr = {textView, textView2, textView3, textView4, textView5};
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            TextView textView6 = textViewArr[i3];
            SpannableString spannableString = new SpannableString(ViewExtensionsKt.m108775H(textView6));
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            textView6.setText(spannableString);
            i3++;
            textViewArr = textViewArr;
        }
        ((TextView) viewInflate.findViewById(R.id.f117440x)).setText(title);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfDialog.m108374i(this.f118051b, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfDialog.m108375j(this.f118056b, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfDialog.m108376k(this.f118108b, view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfDialog.m108377l(this.f118221b, view);
            }
        });
        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfDialog.m108378m(this.f118228b, view);
            }
        });
        MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(context), null, viewInflate, true, false, false, false, 57, null), Integer.valueOf(positiveButton), null, new Function1() { // from class: com.kursx.smartbook.shared.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PdfDialog.m108379n(onPositive, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }
}
