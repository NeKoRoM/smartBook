package com.kursx.smartbook.reader.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import coil.Coil;
import coil.request.ImageRequest;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.item.SbParagraphItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ,\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/SB2ImageHolder;", "Lcom/kursx/smartbook/reader/holder/ImageHolder;", "Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "Ljava/io/File;", "", "showImage", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "", C14170v8.h.f104147L, "item", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "l", "(ILcom/kursx/smartbook/reader/item/SbParagraphItem;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function1;", "o", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SB2ImageHolder extends ImageHolder<SbParagraphItem> {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 showImage;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/SB2ImageHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "name", "Ljava/io/File;", "a", "(Landroid/content/Context;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;)Ljava/io/File;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final File m105571a(Context context, BookEntity bookEntity, String name) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(bookEntity, "bookEntity");
            Intrinsics.m151744j(name, "name");
            File externalFilesDir = context.getExternalFilesDir("/imgs/");
            if (externalFilesDir == null) {
                externalFilesDir = new File(context.getFilesDir(), "imgs");
            }
            File file = new File(externalFilesDir, bookEntity.m101713r());
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, name);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SB2ImageHolder(ViewGroup parent, Function1 showImage) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(showImage, "showImage");
        this.showImage = showImage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m105569m(SB2ImageHolder sB2ImageHolder, File file, ReaderAdapter readerAdapter, int i3, View view) {
        sB2ImageHolder.showImage.invoke(file);
        readerAdapter.m105227i(i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.reader.holder.ImageHolder
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Object mo105437f(final int i3, SbParagraphItem sbParagraphItem, final ReaderAdapter readerAdapter, Continuation continuation) {
        SB2ImageHolder$bind$1 sB2ImageHolder$bind$1;
        final SB2ImageHolder sB2ImageHolder;
        if (continuation instanceof SB2ImageHolder$bind$1) {
            sB2ImageHolder$bind$1 = (SB2ImageHolder$bind$1) continuation;
            int i4 = sB2ImageHolder$bind$1.f113548r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sB2ImageHolder$bind$1.f113548r = i4 - Integer.MIN_VALUE;
            } else {
                sB2ImageHolder$bind$1 = new SB2ImageHolder$bind$1(this, continuation);
            }
        } else {
            sB2ImageHolder$bind$1 = new SB2ImageHolder$bind$1(this, continuation);
        }
        Object obj = sB2ImageHolder$bind$1.f113546p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = sB2ImageHolder$bind$1.f113548r;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            sB2ImageHolder$bind$1.f113542l = this;
            sB2ImageHolder$bind$1.f113543m = sbParagraphItem;
            sB2ImageHolder$bind$1.f113544n = readerAdapter;
            sB2ImageHolder$bind$1.f113545o = i3;
            sB2ImageHolder$bind$1.f113548r = 1;
            if (super.mo105437f(i3, sbParagraphItem, readerAdapter, sB2ImageHolder$bind$1) == objF) {
                return objF;
            }
            sB2ImageHolder = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = sB2ImageHolder$bind$1.f113545o;
            readerAdapter = (ReaderAdapter) sB2ImageHolder$bind$1.f113544n;
            sbParagraphItem = (SbParagraphItem) sB2ImageHolder$bind$1.f113543m;
            sB2ImageHolder = (SB2ImageHolder) sB2ImageHolder$bind$1.f113542l;
            ResultKt.m150695b(obj);
        }
        Context context = sB2ImageHolder.itemView.getContext();
        Companion companion = INSTANCE;
        Intrinsics.m151741g(context);
        BookEntity bookEntity = readerAdapter.getReaderUIState().getChapterModel().getBookEntity();
        String strMo105582a = sbParagraphItem.mo105582a();
        Intrinsics.m151741g(strMo105582a);
        final File fileM105571a = companion.m105571a(context, bookEntity, StringsKt.m157963J(strMo105582a, "#", "", false, 4, null));
        ImageView image = sB2ImageHolder.getImage();
        Coil.m42789a(image.getContext()).mo42823a(new ImageRequest.Builder(image.getContext()).m43215b(fileM105571a).m43219k(image).m43214a());
        sB2ImageHolder.getImage().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SB2ImageHolder.m105569m(this.f113598b, fileM105571a, readerAdapter, i3, view);
            }
        });
        return Unit.f175455a;
    }
}
