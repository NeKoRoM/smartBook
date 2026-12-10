package com.kursx.smartbook.imports;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.view.result.ActivityResultLauncher;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.routing.Router;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class BookImportsDialog$onCreateView$1$7 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ LinkedHashMap f110533b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ BookImportsDialog f110534c;

    BookImportsDialog$onCreateView$1$7(LinkedHashMap linkedHashMap, BookImportsDialog bookImportsDialog) {
        this.f110533b = linkedHashMap;
        this.f110534c = bookImportsDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m103632l(BookImportsDialog bookImportsDialog, String query) {
        Intrinsics.m151744j(query, "query");
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), "https://www.google.com/search?q=" + query + "%20" + bookImportsDialog.getString(com.kursx.smartbook.shared.R.string.f117541J0) + "%20epub", null, 2, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m103633m(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m103634n(BookImportsDialog bookImportsDialog) {
        Router.DefaultImpls.m108934c(bookImportsDialog.m103624n0(), DestinationActivity.Parallator.f117285b, null, false, false, null, 30, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m103635o(BookImportsDialog bookImportsDialog) {
        try {
            bookImportsDialog.txtChooser.m420a(Unit.f175455a);
        } catch (ActivityNotFoundException unused) {
            Context contextRequireContext = bookImportsDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101034f(contextRequireContext, "File manager not found", 0, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m103636p(BookImportsDialog bookImportsDialog) {
        ActivityResultLauncher activityResultLauncher = bookImportsDialog.fileChooser;
        Unit unit = Unit.f175455a;
        activityResultLauncher.m420a(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m103637t(BookImportsDialog bookImportsDialog) {
        PdfDialog pdfDialogM103620j0 = bookImportsDialog.m103620j0();
        Context contextRequireContext = bookImportsDialog.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        String string = bookImportsDialog.getString(com.kursx.smartbook.shared.R.string.f117834p1);
        Intrinsics.m151743i(string, "getString(...)");
        PdfDialog.m108373h(pdfDialogM103620j0, contextRequireContext, string, android.R.string.ok, null, 8, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m103638k((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public final void m103638k(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-729076078, i3, -1, "com.kursx.smartbook.imports.BookImportsDialog.onCreateView.<anonymous>.<anonymous> (BookImportsDialog.kt:120)");
        }
        LinkedHashMap linkedHashMap = this.f110533b;
        composer.mo14936q(-1310837124);
        boolean zMo14911N = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog = this.f110534c;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1() { // from class: com.kursx.smartbook.imports.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookImportsDialog$onCreateView$1$7.m103632l(bookImportsDialog, (String) obj);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function1 function1 = (Function1) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(-1310830366);
        boolean zMo14911N2 = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog2 = this.f110534c;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.imports.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog$onCreateView$1$7.m103634n(bookImportsDialog2);
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function0 function0 = (Function0) objMo14909L2;
        composer.mo14933n();
        composer.mo14936q(-1310825370);
        boolean zMo14911N3 = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog3 = this.f110534c;
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.imports.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog$onCreateView$1$7.m103635o(bookImportsDialog3);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        Function0 function2 = (Function0) objMo14909L3;
        composer.mo14933n();
        composer.mo14936q(-1310816375);
        boolean zMo14911N4 = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog4 = this.f110534c;
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14911N4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
            objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.imports.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog$onCreateView$1$7.m103636p(bookImportsDialog4);
                }
            };
            composer.mo14902E(objMo14909L4);
        }
        Function0 function3 = (Function0) objMo14909L4;
        composer.mo14933n();
        composer.mo14936q(-1310813240);
        boolean zMo14911N5 = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog5 = this.f110534c;
        Object objMo14909L5 = composer.mo14909L();
        if (zMo14911N5 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
            objMo14909L5 = new Function0() { // from class: com.kursx.smartbook.imports.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog$onCreateView$1$7.m103637t(bookImportsDialog5);
                }
            };
            composer.mo14902E(objMo14909L5);
        }
        Function0 function4 = (Function0) objMo14909L5;
        composer.mo14933n();
        composer.mo14936q(-1310807206);
        boolean zMo14911N6 = composer.mo14911N(this.f110534c);
        final BookImportsDialog bookImportsDialog6 = this.f110534c;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N6 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
            objMo14909L6 = new Function0() { // from class: com.kursx.smartbook.imports.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog$onCreateView$1$7.m103633m(bookImportsDialog6);
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        composer.mo14933n();
        BooksImportScreenKt.m103654g(linkedHashMap, function1, function0, function2, function3, function4, (Function0) objMo14909L6, null, composer, 0, 128);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }
}
