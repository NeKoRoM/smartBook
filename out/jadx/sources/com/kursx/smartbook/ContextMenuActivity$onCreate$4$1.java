package com.kursx.smartbook;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.shared.extensions.IntentExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.view.DropDown;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.ContextMenuActivity$onCreate$4$1", m151441f = "ContextMenuActivity.kt", m151442l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ContextMenuActivity$onCreate$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105158l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ContextMenuActivity f105159m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ProgressBar f105160n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContextMenuActivity$onCreate$4$1(ContextMenuActivity contextMenuActivity, ProgressBar progressBar, Continuation continuation) {
        super(2, continuation);
        this.f105159m = contextMenuActivity;
        this.f105160n = progressBar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContextMenuActivity$onCreate$4$1(this.f105159m, this.f105160n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ContextMenuActivity$onCreate$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105158l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BooksDao booksDaoM99394x0 = this.f105159m.m99394x0();
            this.f105158l = 1;
            obj = booksDaoM99394x0.mo101447m(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        final List list = (List) obj;
        DropDown dropDown = (DropDown) this.f105159m.findViewById(R.id.f105576j);
        Spinner spinner = dropDown.getSpinner();
        int i4 = com.kursx.smartbook.shared.R.layout.f117453l;
        List listE = CollectionsKt.m151033e(this.f105159m.getString(com.kursx.smartbook.shared.R.string.f117531I));
        List<BookEntity> list2 = list;
        ContextMenuActivity contextMenuActivity = this.f105159m;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        for (BookEntity bookEntity : list2) {
            String string = contextMenuActivity.getString(com.kursx.smartbook.shared.R.string.f117907x2);
            Intrinsics.m151743i(string, "getString(...)");
            arrayList.add(bookEntity.m101709n(string));
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter<String>(this.f105159m, i4, CollectionsKt.m151106T0(listE, arrayList)) { // from class: com.kursx.smartbook.ContextMenuActivity$onCreate$4$1.1
        });
        Spinner spinner2 = dropDown.getSpinner();
        final ContextMenuActivity contextMenuActivity2 = this.f105159m;
        spinner2.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.ContextMenuActivity$onCreate$4$1.3
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                if (position == 0) {
                    return;
                }
                Intent intent = new Intent(contextMenuActivity2, (Class<?>) ParallatorActivity.class);
                intent.setAction(contextMenuActivity2.getIntent().getAction());
                intent.putExtras(contextMenuActivity2.getIntent());
                intent.putExtra("android.intent.extra.TEXT", IntentExtensionsKt.m108745a(intent));
                intent.putExtra("BOOK_ID", ((BookEntity) list.get(position - 1)).getId());
                contextMenuActivity2.startActivity(intent);
                contextMenuActivity2.finish();
            }
        });
        ProgressBar progressBar = this.f105160n;
        Intrinsics.m151741g(progressBar);
        ViewExtensionsKt.m108795p(progressBar);
        Intrinsics.m151741g(dropDown);
        ViewExtensionsKt.m108797r(dropDown);
        return Unit.f175455a;
    }
}
