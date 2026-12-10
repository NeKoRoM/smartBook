package com.kursx.smartbook.chapters.statistics;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.chapters.R;
import com.kursx.smartbook.chapters.databinding.DialogBookStatisticsBinding;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/BookStatisticsDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/chapters/databinding/DialogBookStatisticsBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "a0", "()Lcom/kursx/smartbook/chapters/databinding/DialogBookStatisticsBinding;", "binding", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "i", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "f0", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "j", "Lcom/kursx/smartbook/db/dao/BooksDao;", "c0", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "Lcom/kursx/smartbook/shared/routing/Router;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "g0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/db/DatabaseHelper;", "l", "Lcom/kursx/smartbook/db/DatabaseHelper;", "d0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDatabaseHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "databaseHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "m", "Lcom/kursx/smartbook/common/files/FilesManager;", "e0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "o", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "b0", "()Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "setBookStatisticsRepository", "(Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "bookStatisticsRepository", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class BookStatisticsDialog extends Hilt_BookStatisticsDialog {

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ KProperty[] f106870p = {Reflection.m151775j(new PropertyReference1Impl(BookStatisticsDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/chapters/databinding/DialogBookStatisticsBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.statistics.BookStatisticsDialog$onViewCreated$2 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.BookStatisticsDialog$onViewCreated$2", m151441f = "BookStatisticsDialog.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN, 80, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT, 87, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
    static final class C145222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f106879l;

        /* JADX INFO: renamed from: m */
        Object f106880m;

        /* JADX INFO: renamed from: n */
        Object f106881n;

        /* JADX INFO: renamed from: o */
        int f106882o;

        /* JADX INFO: renamed from: p */
        int f106883p;

        /* JADX INFO: renamed from: q */
        long f106884q;

        /* JADX INFO: renamed from: r */
        int f106885r;

        C145222(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m100886i(BookStatisticsDialog bookStatisticsDialog, View view) {
            bookStatisticsDialog.dismiss();
            Router routerM100884g0 = bookStatisticsDialog.m100884g0();
            Bundle bundleRequireArguments = bookStatisticsDialog.requireArguments();
            Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
            Router.DefaultImpls.m108935d(routerM100884g0, new Router.BottomSheet.WordStatistics(BundleExtensionsKt.m108713b(bundleRequireArguments, "FILE_NAME"), null, 2, null), null, 2, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BookStatisticsDialog.this.new C145222(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145222) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00ef A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:22:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x010a  */
        /* JADX WARN: Code duplicated, block: B:26:0x013a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x015a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x015b  */
        /* JADX WARN: Code duplicated, block: B:33:0x0186 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0187  */
        /* JADX WARN: Code duplicated, block: B:37:0x01d8  */
        /* JADX WARN: Code duplicated, block: B:39:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:42:0x0219  */
        /* JADX WARN: Code duplicated, block: B:44:0x0234  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookEntity bookEntityMo101436b;
            Object objM101557j;
            String str;
            BookStatisticsEntity bookStatisticsEntity;
            ReadingTimeRepository readingTimeRepositoryM100883f0;
            BookStatisticsRepository bookStatisticsRepositoryM100879b0;
            FilesManager filesManagerM100882e0;
            DatabaseHelper databaseHelperM100881d0;
            String str2;
            BookStatisticsEntity bookStatisticsEntity2;
            DateTime dateTime;
            Object objM101723b;
            BookStatisticsEntity bookStatisticsEntity3;
            DateTime dateTime2;
            String strM108203c;
            Object objMo101609o;
            int iIntValue;
            Object objMo101595a;
            String str3;
            BookStatisticsEntity bookStatisticsEntity4;
            int i3;
            int clicks;
            long remainTimeMilliSeconds;
            Object objM101733l;
            int i4;
            int iIntValue2;
            ArrayList arrayListH;
            BookStatisticsDialog bookStatisticsDialog;
            Object objF = IntrinsicsKt.m151432f();
            switch (this.f106885r) {
                case 0:
                    ResultKt.m150695b(obj);
                    Bundle bundleRequireArguments = BookStatisticsDialog.this.requireArguments();
                    Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
                    String strM108713b = BundleExtensionsKt.m108713b(bundleRequireArguments, "FILE_NAME");
                    Bundle bundleRequireArguments2 = BookStatisticsDialog.this.requireArguments();
                    Intrinsics.m151743i(bundleRequireArguments2, "requireArguments(...)");
                    String strM108713b2 = BundleExtensionsKt.m108713b(bundleRequireArguments2, "BOOK_NAME_ID");
                    bookEntityMo101436b = BookStatisticsDialog.this.m100880c0().mo101436b(strM108713b);
                    Intrinsics.m151741g(bookEntityMo101436b);
                    BookStatisticsRepository bookStatisticsRepositoryM100879b1 = BookStatisticsDialog.this.m100879b0();
                    this.f106879l = strM108713b2;
                    this.f106880m = bookEntityMo101436b;
                    this.f106885r = 1;
                    objM101557j = bookStatisticsRepositoryM100879b1.m101557j(strM108713b, this);
                    if (objM101557j == objF) {
                        return objF;
                    }
                    str = strM108713b2;
                    bookStatisticsEntity = (BookStatisticsEntity) objM101557j;
                    readingTimeRepositoryM100883f0 = BookStatisticsDialog.this.m100883f0();
                    bookStatisticsRepositoryM100879b0 = BookStatisticsDialog.this.m100879b0();
                    filesManagerM100882e0 = BookStatisticsDialog.this.m100882e0();
                    databaseHelperM100881d0 = BookStatisticsDialog.this.m100881d0();
                    this.f106879l = str;
                    this.f106880m = bookStatisticsEntity;
                    this.f106885r = 2;
                    if (BookStatisticsDialogKt.m100889b(bookStatisticsEntity, readingTimeRepositoryM100883f0, bookEntityMo101436b, bookStatisticsRepositoryM100879b0, filesManagerM100882e0, databaseHelperM100881d0, this) == objF) {
                        return objF;
                    }
                    str2 = str;
                    bookStatisticsEntity2 = bookStatisticsEntity;
                    dateTime = DateTime.f117260a;
                    ReadingTimeRepository readingTimeRepositoryM100883f1 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = str2;
                    this.f106880m = bookStatisticsEntity2;
                    this.f106881n = dateTime;
                    this.f106885r = 3;
                    objM101723b = bookStatisticsEntity2.m101723b(readingTimeRepositoryM100883f1, this);
                    if (objM101723b == objF) {
                        return objF;
                    }
                    bookStatisticsEntity3 = bookStatisticsEntity2;
                    dateTime2 = dateTime;
                    strM108203c = dateTime2.m108203c(((Number) objM101723b).longValue() * 1000);
                    ReadingTimeRepository readingTimeRepositoryM100883f2 = BookStatisticsDialog.this.m100883f0();
                    String strM108731c = ExtensionsKt.m108731c(new Date());
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106881n = null;
                    this.f106885r = 4;
                    objMo101609o = readingTimeRepositoryM100883f2.mo101609o(str2, strM108731c, this);
                    if (objMo101609o == objF) {
                        return objF;
                    }
                    iIntValue = ((Number) objMo101609o).intValue();
                    ReadingTimeRepository readingTimeRepositoryM100883f3 = BookStatisticsDialog.this.m100883f0();
                    String strM101722a = bookStatisticsEntity3.m101722a();
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106882o = iIntValue;
                    this.f106885r = 5;
                    objMo101595a = readingTimeRepositoryM100883f3.mo101595a(strM101722a, this);
                    if (objMo101595a == objF) {
                        return objF;
                    }
                    str3 = strM108203c;
                    bookStatisticsEntity4 = bookStatisticsEntity3;
                    i3 = iIntValue;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f4 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f4, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i5 = R.drawable.f106740b;
                    String string = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string, "getString(...)");
                    BookStatisticsItem bookStatisticsItem = new BookStatisticsItem(i5, string, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i6 = R.drawable.f106742d;
                    String string2 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string2, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem, new BookStatisticsItem(i6, string2, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i7 = R.drawable.f106743e;
                        String string3 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string3, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i7, string3, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i8 = R.drawable.f106744f;
                        String string4 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string4, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i8, string4, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i9 = R.drawable.f106741c;
                        String string5 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string5, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i9, string5, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i10 = R.drawable.f106739a;
                        String string6 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string6, "getString(...)");
                        String string7 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string7, "getString(...)");
                        String str4 = String.format(string7, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str4, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i10, string6, str4));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog2 = BookStatisticsDialog.this;
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog2, view);
                        }
                    });
                    return Unit.f175455a;
                case 1:
                    BookEntity bookEntity = (BookEntity) this.f106880m;
                    String str5 = (String) this.f106879l;
                    ResultKt.m150695b(obj);
                    bookEntityMo101436b = bookEntity;
                    str = str5;
                    objM101557j = obj;
                    bookStatisticsEntity = (BookStatisticsEntity) objM101557j;
                    readingTimeRepositoryM100883f0 = BookStatisticsDialog.this.m100883f0();
                    bookStatisticsRepositoryM100879b0 = BookStatisticsDialog.this.m100879b0();
                    filesManagerM100882e0 = BookStatisticsDialog.this.m100882e0();
                    databaseHelperM100881d0 = BookStatisticsDialog.this.m100881d0();
                    this.f106879l = str;
                    this.f106880m = bookStatisticsEntity;
                    this.f106885r = 2;
                    if (BookStatisticsDialogKt.m100889b(bookStatisticsEntity, readingTimeRepositoryM100883f0, bookEntityMo101436b, bookStatisticsRepositoryM100879b0, filesManagerM100882e0, databaseHelperM100881d0, this) == objF) {
                        return objF;
                    }
                    str2 = str;
                    bookStatisticsEntity2 = bookStatisticsEntity;
                    dateTime = DateTime.f117260a;
                    ReadingTimeRepository readingTimeRepositoryM100883f5 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = str2;
                    this.f106880m = bookStatisticsEntity2;
                    this.f106881n = dateTime;
                    this.f106885r = 3;
                    objM101723b = bookStatisticsEntity2.m101723b(readingTimeRepositoryM100883f5, this);
                    if (objM101723b == objF) {
                        return objF;
                    }
                    bookStatisticsEntity3 = bookStatisticsEntity2;
                    dateTime2 = dateTime;
                    strM108203c = dateTime2.m108203c(((Number) objM101723b).longValue() * 1000);
                    ReadingTimeRepository readingTimeRepositoryM100883f6 = BookStatisticsDialog.this.m100883f0();
                    String strM108731c2 = ExtensionsKt.m108731c(new Date());
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106881n = null;
                    this.f106885r = 4;
                    objMo101609o = readingTimeRepositoryM100883f6.mo101609o(str2, strM108731c2, this);
                    if (objMo101609o == objF) {
                        return objF;
                    }
                    iIntValue = ((Number) objMo101609o).intValue();
                    ReadingTimeRepository readingTimeRepositoryM100883f7 = BookStatisticsDialog.this.m100883f0();
                    String strM101722a2 = bookStatisticsEntity3.m101722a();
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106882o = iIntValue;
                    this.f106885r = 5;
                    objMo101595a = readingTimeRepositoryM100883f7.mo101595a(strM101722a2, this);
                    if (objMo101595a == objF) {
                        return objF;
                    }
                    str3 = strM108203c;
                    bookStatisticsEntity4 = bookStatisticsEntity3;
                    i3 = iIntValue;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f8 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f8, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i11 = R.drawable.f106740b;
                    String string8 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string8, "getString(...)");
                    BookStatisticsItem bookStatisticsItem2 = new BookStatisticsItem(i11, string8, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i12 = R.drawable.f106742d;
                    String string9 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string9, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem2, new BookStatisticsItem(i12, string9, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i13 = R.drawable.f106743e;
                        String string10 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string10, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i13, string10, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i14 = R.drawable.f106744f;
                        String string11 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string11, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i14, string11, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i15 = R.drawable.f106741c;
                        String string12 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string12, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i15, string12, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i16 = R.drawable.f106739a;
                        String string13 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string13, "getString(...)");
                        String string14 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string14, "getString(...)");
                        String str6 = String.format(string14, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str6, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i16, string13, str6));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button2 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog3 = BookStatisticsDialog.this;
                    button2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog3, view);
                        }
                    });
                    return Unit.f175455a;
                case 2:
                    bookStatisticsEntity2 = (BookStatisticsEntity) this.f106880m;
                    String str7 = (String) this.f106879l;
                    ResultKt.m150695b(obj);
                    str2 = str7;
                    dateTime = DateTime.f117260a;
                    ReadingTimeRepository readingTimeRepositoryM100883f9 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = str2;
                    this.f106880m = bookStatisticsEntity2;
                    this.f106881n = dateTime;
                    this.f106885r = 3;
                    objM101723b = bookStatisticsEntity2.m101723b(readingTimeRepositoryM100883f9, this);
                    if (objM101723b == objF) {
                        return objF;
                    }
                    bookStatisticsEntity3 = bookStatisticsEntity2;
                    dateTime2 = dateTime;
                    strM108203c = dateTime2.m108203c(((Number) objM101723b).longValue() * 1000);
                    ReadingTimeRepository readingTimeRepositoryM100883f10 = BookStatisticsDialog.this.m100883f0();
                    String strM108731c3 = ExtensionsKt.m108731c(new Date());
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106881n = null;
                    this.f106885r = 4;
                    objMo101609o = readingTimeRepositoryM100883f10.mo101609o(str2, strM108731c3, this);
                    if (objMo101609o == objF) {
                        return objF;
                    }
                    iIntValue = ((Number) objMo101609o).intValue();
                    ReadingTimeRepository readingTimeRepositoryM100883f11 = BookStatisticsDialog.this.m100883f0();
                    String strM101722a3 = bookStatisticsEntity3.m101722a();
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106882o = iIntValue;
                    this.f106885r = 5;
                    objMo101595a = readingTimeRepositoryM100883f11.mo101595a(strM101722a3, this);
                    if (objMo101595a == objF) {
                        return objF;
                    }
                    str3 = strM108203c;
                    bookStatisticsEntity4 = bookStatisticsEntity3;
                    i3 = iIntValue;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f12 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f12, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i17 = R.drawable.f106740b;
                    String string15 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string15, "getString(...)");
                    BookStatisticsItem bookStatisticsItem3 = new BookStatisticsItem(i17, string15, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i18 = R.drawable.f106742d;
                    String string16 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string16, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem3, new BookStatisticsItem(i18, string16, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i19 = R.drawable.f106743e;
                        String string17 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string17, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i19, string17, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i110 = R.drawable.f106744f;
                        String string18 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string18, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i110, string18, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i111 = R.drawable.f106741c;
                        String string19 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string19, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i111, string19, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i112 = R.drawable.f106739a;
                        String string110 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string110, "getString(...)");
                        String string111 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string111, "getString(...)");
                        String str8 = String.format(string111, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str8, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i112, string110, str8));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button3 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog4 = BookStatisticsDialog.this;
                    button3.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog4, view);
                        }
                    });
                    return Unit.f175455a;
                case 3:
                    dateTime2 = (DateTime) this.f106881n;
                    bookStatisticsEntity3 = (BookStatisticsEntity) this.f106880m;
                    str2 = (String) this.f106879l;
                    ResultKt.m150695b(obj);
                    objM101723b = obj;
                    strM108203c = dateTime2.m108203c(((Number) objM101723b).longValue() * 1000);
                    ReadingTimeRepository readingTimeRepositoryM100883f13 = BookStatisticsDialog.this.m100883f0();
                    String strM108731c4 = ExtensionsKt.m108731c(new Date());
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106881n = null;
                    this.f106885r = 4;
                    objMo101609o = readingTimeRepositoryM100883f13.mo101609o(str2, strM108731c4, this);
                    if (objMo101609o == objF) {
                        return objF;
                    }
                    iIntValue = ((Number) objMo101609o).intValue();
                    ReadingTimeRepository readingTimeRepositoryM100883f14 = BookStatisticsDialog.this.m100883f0();
                    String strM101722a4 = bookStatisticsEntity3.m101722a();
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106882o = iIntValue;
                    this.f106885r = 5;
                    objMo101595a = readingTimeRepositoryM100883f14.mo101595a(strM101722a4, this);
                    if (objMo101595a == objF) {
                        return objF;
                    }
                    str3 = strM108203c;
                    bookStatisticsEntity4 = bookStatisticsEntity3;
                    i3 = iIntValue;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f15 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f15, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i113 = R.drawable.f106740b;
                    String string112 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string112, "getString(...)");
                    BookStatisticsItem bookStatisticsItem4 = new BookStatisticsItem(i113, string112, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i114 = R.drawable.f106742d;
                    String string113 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string113, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem4, new BookStatisticsItem(i114, string113, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i115 = R.drawable.f106743e;
                        String string114 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string114, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i115, string114, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i116 = R.drawable.f106744f;
                        String string115 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string115, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i116, string115, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i117 = R.drawable.f106741c;
                        String string116 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string116, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i117, string116, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i118 = R.drawable.f106739a;
                        String string117 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string117, "getString(...)");
                        String string118 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string118, "getString(...)");
                        String str9 = String.format(string118, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str9, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i118, string117, str9));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button4 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog5 = BookStatisticsDialog.this;
                    button4.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog5, view);
                        }
                    });
                    return Unit.f175455a;
                case 4:
                    strM108203c = (String) this.f106880m;
                    bookStatisticsEntity3 = (BookStatisticsEntity) this.f106879l;
                    ResultKt.m150695b(obj);
                    objMo101609o = obj;
                    iIntValue = ((Number) objMo101609o).intValue();
                    ReadingTimeRepository readingTimeRepositoryM100883f16 = BookStatisticsDialog.this.m100883f0();
                    String strM101722a5 = bookStatisticsEntity3.m101722a();
                    this.f106879l = bookStatisticsEntity3;
                    this.f106880m = strM108203c;
                    this.f106882o = iIntValue;
                    this.f106885r = 5;
                    objMo101595a = readingTimeRepositoryM100883f16.mo101595a(strM101722a5, this);
                    if (objMo101595a == objF) {
                        return objF;
                    }
                    str3 = strM108203c;
                    bookStatisticsEntity4 = bookStatisticsEntity3;
                    i3 = iIntValue;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f17 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f17, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i119 = R.drawable.f106740b;
                    String string119 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string119, "getString(...)");
                    BookStatisticsItem bookStatisticsItem5 = new BookStatisticsItem(i119, string119, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i1110 = R.drawable.f106742d;
                    String string1110 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string1110, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem5, new BookStatisticsItem(i1110, string1110, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i1111 = R.drawable.f106743e;
                        String string1111 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string1111, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i1111, string1111, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i1112 = R.drawable.f106744f;
                        String string1112 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string1112, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i1112, string1112, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i1113 = R.drawable.f106741c;
                        String string1113 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string1113, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i1113, string1113, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i1114 = R.drawable.f106739a;
                        String string1114 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string1114, "getString(...)");
                        String string1115 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string1115, "getString(...)");
                        String str10 = String.format(string1115, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str10, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i1114, string1114, str10));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button5 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog6 = BookStatisticsDialog.this;
                    button5.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog6, view);
                        }
                    });
                    return Unit.f175455a;
                case 5:
                    i3 = this.f106882o;
                    String str11 = (String) this.f106880m;
                    BookStatisticsEntity bookStatisticsEntity5 = (BookStatisticsEntity) this.f106879l;
                    ResultKt.m150695b(obj);
                    objMo101595a = obj;
                    str3 = str11;
                    bookStatisticsEntity4 = bookStatisticsEntity5;
                    clicks = bookStatisticsEntity4.getClicks() + ((Number) objMo101595a).intValue();
                    remainTimeMilliSeconds = bookStatisticsEntity4.getRemainTimeMilliSeconds();
                    ReadingTimeRepository readingTimeRepositoryM100883f18 = BookStatisticsDialog.this.m100883f0();
                    this.f106879l = bookStatisticsEntity4;
                    this.f106880m = str3;
                    this.f106882o = i3;
                    this.f106883p = clicks;
                    this.f106884q = remainTimeMilliSeconds;
                    this.f106885r = 6;
                    objM101733l = bookStatisticsEntity4.m101733l(readingTimeRepositoryM100883f18, this);
                    if (objM101733l == objF) {
                        return objF;
                    }
                    i4 = i3;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i1115 = R.drawable.f106740b;
                    String string1116 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string1116, "getString(...)");
                    BookStatisticsItem bookStatisticsItem6 = new BookStatisticsItem(i1115, string1116, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i1116 = R.drawable.f106742d;
                    String string1117 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string1117, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem6, new BookStatisticsItem(i1116, string1117, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i1117 = R.drawable.f106743e;
                        String string1118 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string1118, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i1117, string1118, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i1118 = R.drawable.f106744f;
                        String string1119 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string1119, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i1118, string1119, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i1119 = R.drawable.f106741c;
                        String string11110 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string11110, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i1119, string11110, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i11110 = R.drawable.f106739a;
                        String string11111 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string11111, "getString(...)");
                        String string11112 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string11112, "getString(...)");
                        String str12 = String.format(string11112, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str12, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i11110, string11111, str12));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button6 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog7 = BookStatisticsDialog.this;
                    button6.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog7, view);
                        }
                    });
                    return Unit.f175455a;
                case 6:
                    long j3 = this.f106884q;
                    clicks = this.f106883p;
                    i4 = this.f106882o;
                    str3 = (String) this.f106880m;
                    bookStatisticsEntity4 = (BookStatisticsEntity) this.f106879l;
                    ResultKt.m150695b(obj);
                    remainTimeMilliSeconds = j3;
                    objM101733l = obj;
                    iIntValue2 = ((Number) objM101733l).intValue();
                    int i11111 = R.drawable.f106740b;
                    String string11113 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117865s5);
                    Intrinsics.m151743i(string11113, "getString(...)");
                    BookStatisticsItem bookStatisticsItem7 = new BookStatisticsItem(i11111, string11113, bookStatisticsEntity4.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
                    int i11112 = R.drawable.f106742d;
                    String string11114 = BookStatisticsDialog.this.getString(com.kursx.smartbook.shared.R.string.f117777i7);
                    Intrinsics.m151743i(string11114, "getString(...)");
                    arrayListH = CollectionsKt.m151036h(bookStatisticsItem7, new BookStatisticsItem(i11112, string11114, str3));
                    bookStatisticsDialog = BookStatisticsDialog.this;
                    if (i4 > 0) {
                        int i11113 = R.drawable.f106743e;
                        String string11115 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117786j7);
                        Intrinsics.m151743i(string11115, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i11113, string11115, DateTime.f117260a.m108203c(((long) i4) * 1000)));
                    }
                    if (iIntValue2 > 0) {
                        int i11114 = R.drawable.f106744f;
                        String string11116 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117683Y7);
                        Intrinsics.m151743i(string11116, "getString(...)");
                        arrayListH.add(new BookStatisticsItem(i11114, string11116, String.valueOf(iIntValue2)));
                    }
                    if (remainTimeMilliSeconds > 0) {
                        int i11115 = R.drawable.f106741c;
                        String string11117 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117546J5);
                        Intrinsics.m151743i(string11117, "getString(...)");
                        arrayListH.add(2, new BookStatisticsItem(i11115, string11117, DateTime.f117260a.m108203c(remainTimeMilliSeconds)));
                    }
                    if (clicks > 0) {
                        int i11116 = R.drawable.f106739a;
                        String string11118 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117674X7);
                        Intrinsics.m151743i(string11118, "getString(...)");
                        String string11119 = bookStatisticsDialog.getString(com.kursx.smartbook.shared.R.string.f117665W7);
                        Intrinsics.m151743i(string11119, "getString(...)");
                        String str13 = String.format(string11119, Arrays.copyOf(new Object[]{Boxing.m151437e(bookStatisticsEntity4.getReadWords() / clicks)}, 1));
                        Intrinsics.m151743i(str13, "format(...)");
                        arrayListH.add(new BookStatisticsItem(i11116, string11118, str13));
                    }
                    BookStatisticsDialog.this.m100878a0().f106822b.setAdapter(new BookStatisticsAdapter(arrayListH));
                    Button button7 = BookStatisticsDialog.this.m100878a0().f106823c;
                    final BookStatisticsDialog bookStatisticsDialog8 = BookStatisticsDialog.this;
                    button7.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BookStatisticsDialog.C145222.m100886i(bookStatisticsDialog8, view);
                        }
                    });
                    return Unit.f175455a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public BookStatisticsDialog() {
        super(R.layout.f106785b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<BookStatisticsDialog, DialogBookStatisticsBinding>() { // from class: com.kursx.smartbook.chapters.statistics.BookStatisticsDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogBookStatisticsBinding.m100863a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final DialogBookStatisticsBinding m100878a0() {
        return (DialogBookStatisticsBinding) this.binding.getValue(this, f106870p[0]);
    }

    /* JADX INFO: renamed from: b0 */
    public final BookStatisticsRepository m100879b0() {
        BookStatisticsRepository bookStatisticsRepository = this.bookStatisticsRepository;
        if (bookStatisticsRepository != null) {
            return bookStatisticsRepository;
        }
        Intrinsics.m151734B("bookStatisticsRepository");
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final BooksDao m100880c0() {
        BooksDao booksDao = this.booksDao;
        if (booksDao != null) {
            return booksDao;
        }
        Intrinsics.m151734B("booksDao");
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final DatabaseHelper m100881d0() {
        DatabaseHelper databaseHelper = this.databaseHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("databaseHelper");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final FilesManager m100882e0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final ReadingTimeRepository m100883f0() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final Router m100884g0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        RecyclerView recyclerView = m100878a0().f106822b;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new C145222(null), 3, null);
    }
}
