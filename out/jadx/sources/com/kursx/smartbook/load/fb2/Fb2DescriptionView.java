package com.kursx.smartbook.load.fb2;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.p504lifecycle.LifecycleOwnerKt;
import coil.Coil;
import coil.request.ImageRequest;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.fb2.Annotation;
import com.kursx.fb2.Binary;
import com.kursx.fb2.ExtensionsKt;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Image;
import com.kursx.fb2.Person;
import com.kursx.fb2.Tag;
import com.kursx.smartbook.book.text.FileParser;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.load.BookDescriptionView;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/load/fb2/Fb2DescriptionView;", "Lcom/kursx/smartbook/load/BookDescriptionView;", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/shared/BaseActivity;", "activity", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "language", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/shared/BaseActivity;Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/load/DefaultBooks;)V", "Lcom/kursx/fb2/FictionBook;", "fb2", "j", "(Lcom/kursx/fb2/FictionBook;Ljava/io/File;)Ljava/lang/String;", "g", "Lcom/kursx/smartbook/db/table/BookEntity;", "i", "()Lcom/kursx/smartbook/db/table/BookEntity;", "setBookEntity", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "h", "Lcom/kursx/fb2/FictionBook;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/fb2/FictionBook;", "setFb2", "(Lcom/kursx/fb2/FictionBook;)V", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "l", "()Landroid/widget/EditText;", "titleEditText", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Fb2DescriptionView extends BookDescriptionView {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private FictionBook fb2;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EditText titleEditText;

    /* JADX INFO: renamed from: com.kursx.smartbook.load.fb2.Fb2DescriptionView$2 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.load.fb2.Fb2DescriptionView$2", m151441f = "Fb2DescriptionView.kt", m151442l = {IronSourceConstants.FIRST_INSTANCE_RESULT}, m151443m = "invokeSuspend")
    static final class C149572 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111163l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ArrayList f111164m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ FictionBook f111165n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ImageView f111166o;

        /* JADX INFO: renamed from: com.kursx.smartbook.load.fb2.Fb2DescriptionView$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.load.fb2.Fb2DescriptionView$2$1", m151441f = "Fb2DescriptionView.kt", m151442l = {}, m151443m = "invokeSuspend")
        @SourceDebugExtension
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f111167l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Binary f111168m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ ImageView f111169n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Binary binary, ImageView imageView, Continuation continuation) {
                super(2, continuation);
                this.f111168m = binary;
                this.f111169n = imageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f111168m, this.f111169n, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f111167l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                byte[] bArrM99287a = ExtensionsKt.m99287a(this.f111168m);
                if (bArrM99287a != null) {
                    ImageView imageView = this.f111169n;
                    Coil.m42789a(imageView.getContext()).mo42823a(new ImageRequest.Builder(imageView.getContext()).m43215b(bArrM99287a).m43219k(imageView).m43214a());
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149572(ArrayList arrayList, FictionBook fictionBook, ImageView imageView, Continuation continuation) {
            super(2, continuation);
            this.f111164m = arrayList;
            this.f111165n = fictionBook;
            this.f111166o = imageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C149572(this.f111164m, this.f111165n, this.f111166o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149572) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strJ;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111163l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                String strM99298b = ((Image) this.f111164m.get(0)).m99298b();
                if (strM99298b == null || (strJ = StringsKt.m157963J(strM99298b, "#", "", false, 4, null)) == null) {
                    strJ = "";
                }
                Binary binary = (Binary) this.f111165n.m99290b().get(strJ);
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(binary, this.f111166o, null);
                this.f111163l = 1;
                if (BuildersKt.m158288g(coroutineDispatcherM158454b, anonymousClass1, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fb2DescriptionView(Router router, final DatabaseHelper dbHelper, BaseActivity activity, View view, File file, BookEntity bookEntity, String language, final LanguageStorage languageStorage, DefaultBooks defaultBooks) {
        FictionBook fictionBookM100332c;
        String str;
        String strM101715t;
        super(file, view, language);
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(defaultBooks, "defaultBooks");
        this.bookEntity = bookEntity;
        View viewFindViewById = view.findViewById(R.id.f111082h);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.titleEditText = (EditText) viewFindViewById;
        try {
            fictionBookM100332c = FileParser.f106021a.m100332c(file);
        } catch (BookException e3) {
            String message = e3.getMessage();
            activity.mo102099r(message == null ? "Error" : message);
            fictionBookM100332c = null;
        }
        View viewM108791l = ViewExtensionsKt.m108791l(view, R.id.f111085k);
        if (fictionBookM100332c != null) {
            this.fb2 = fictionBookM100332c;
            if (this.bookEntity == null) {
                String strM101068k = StringUtil.f107087a.m101068k(m104053j(fictionBookM100332c, file));
                strM101068k = strM101068k.length() == 0 ? String.valueOf(new Date().getTime()) : strM101068k;
                this.bookEntity = dbHelper.getBooksDao().mo101436b(((Object) strM101068k) + FileExtension.FB2.getValue());
            }
            DropDown dropDown = (DropDown) view.findViewById(R.id.f111084j);
            BookEntity bookEntity2 = this.bookEntity;
            m103931e((bookEntity2 == null || (strM101715t = bookEntity2.m101715t()) == null) ? languageStorage.m108348n(fictionBookM100332c.m99293f()) : strM101715t);
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            if (defaultBooks.m103950k(name)) {
                Intrinsics.m151741g(dropDown);
                ViewExtensionsKt.m108796q(dropDown);
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.f111079e);
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.m26177p(constraintLayout);
                constraintSet.m26181t(R.id.f111085k, 6, 0, 6, 0);
                constraintSet.m26171i(constraintLayout);
            } else {
                LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
                Intrinsics.m151741g(dropDown);
                LanguageSpinnerAdapter.Companion.m108321m(companion, router, dropDown, getBookLanguage(), languageStorage, 0, new Function1() { // from class: com.kursx.smartbook.load.fb2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Fb2DescriptionView.m104052h(this.f111182b, dbHelper, (String) obj);
                    }
                }, 16, null);
            }
            ViewExtensionsKt.m108795p(viewM108791l);
            ArrayList arrayListM99324d = fictionBookM100332c.m99292e().m99285c().m99324d();
            View viewFindViewById2 = view.findViewById(R.id.f111083i);
            Intrinsics.m151743i(viewFindViewById2, r14);
            ImageView imageView = (ImageView) viewFindViewById2;
            Intrinsics.m151741g(arrayListM99324d);
            if (arrayListM99324d.isEmpty()) {
                str = null;
                ViewExtensionsKt.m108795p(imageView);
            } else {
                str = null;
                BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(activity), null, null, new C149572(arrayListM99324d, fictionBookM100332c, imageView, null), 3, null);
            }
            ArrayList arrayListM99322b = fictionBookM100332c.m99292e().m99285c().m99322b();
            ArrayList arrayListM99326f = fictionBookM100332c.m99292e().m99285c().m99326f();
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayListM99322b.iterator();
            Intrinsics.m151743i(it, "iterator(...)");
            while (it.hasNext()) {
                sb.append(((Person) it.next()).m99304a());
                sb.append("\n");
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            m103930d(StringsKt.m158044o1(string).toString());
            Iterator it2 = arrayListM99326f.iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((Person) it2.next()).m99304a();
            }
            Annotation annotationM99289a = fictionBookM100332c.m99289a();
            if (annotationM99289a != null) {
                ViewExtensionsKt.m108797r(ViewExtensionsKt.m108791l(view, R.id.f111080f));
                View viewM108791l2 = ViewExtensionsKt.m108791l(view, R.id.f111080f);
                Intrinsics.m151742h(viewM108791l2, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewM108791l2;
                List listM99278c = annotationM99289a.m99278c();
                textView.setText(listM99278c != null ? CollectionsKt.m151091E0(listM99278c, "\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.load.fb2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Fb2DescriptionView.m104054m((Tag) obj);
                    }
                }, 30, null) : str);
            }
            final BookEntity bookEntity3 = this.bookEntity;
            if (bookEntity3 != null) {
                EditText editText = this.titleEditText;
                String string2 = editText.getContext().getString(com.kursx.smartbook.shared.R.string.f117907x2);
                Intrinsics.m151743i(string2, "getString(...)");
                editText.setText(bookEntity3.m101709n(string2));
                this.titleEditText.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.load.fb2.Fb2DescriptionView$special$$inlined$addTextChangedListener$default$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s2) {
                        Object next;
                        Iterator it3 = bookEntity3.getLangs().iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!Intrinsics.m151739e(((LangEntity) next).getLang(), languageStorage.m108345j()));
                        LangEntity langEntity = (LangEntity) next;
                        if (langEntity == null) {
                            bookEntity3.m101689V(String.valueOf(s2));
                            dbHelper.getBooksDao().mo101438d(bookEntity3);
                        } else {
                            langEntity.m101779f(String.valueOf(s2));
                            dbHelper.getBooksDao().mo101441g(langEntity);
                        }
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }
                });
            } else {
                this.titleEditText.setText(m104053j(fictionBookM100332c, file));
            }
            DisplayManager displayManager = DisplayManager.f117298a;
            boolean z2 = getAuthor().length() > 0;
            View viewFindViewById3 = view.findViewById(R.id.f111081g);
            Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
            displayManager.m108241c(z2, viewFindViewById3, getAuthor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m104052h(Fb2DescriptionView fb2DescriptionView, DatabaseHelper databaseHelper, String lang) {
        Intrinsics.m151744j(lang, "lang");
        fb2DescriptionView.m103931e(lang);
        BookEntity bookEntity = fb2DescriptionView.bookEntity;
        if (bookEntity != null) {
            bookEntity.m101687T(fb2DescriptionView.getBookLanguage());
            databaseHelper.getBooksDao().mo101438d(bookEntity);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    private final String m104053j(FictionBook fb2, File file) {
        String strM99323c;
        String strM99306a;
        String strM99323c2;
        if (fb2.m99292e().m99285c() != null && (strM99323c2 = fb2.m99292e().m99285c().m99323c()) != null && strM99323c2.length() != 0) {
            String strM99323c3 = fb2.m99292e().m99285c().m99323c();
            Intrinsics.m151741g(strM99323c3);
            return strM99323c3;
        }
        if (fb2.m99292e().m99283a() != null && (strM99306a = fb2.m99292e().m99283a().m99306a()) != null && strM99306a.length() != 0) {
            String strM99306a2 = fb2.m99292e().m99283a().m99306a();
            Intrinsics.m151741g(strM99306a2);
            return strM99306a2;
        }
        if (fb2.m99292e().m99284b() == null || (strM99323c = fb2.m99292e().m99284b().m99323c()) == null || strM99323c.length() == 0) {
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            return StringExtensionsKt.m108765d(name);
        }
        String strM99323c4 = fb2.m99292e().m99284b().m99323c();
        Intrinsics.m151741g(strM99323c4);
        return strM99323c4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final CharSequence m104054m(Tag tag) {
        String strMo99277a = tag.mo99277a();
        return strMo99277a != null ? strMo99277a : "";
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final FictionBook getFb2() {
        return this.fb2;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final EditText getTitleEditText() {
        return this.titleEditText;
    }
}
