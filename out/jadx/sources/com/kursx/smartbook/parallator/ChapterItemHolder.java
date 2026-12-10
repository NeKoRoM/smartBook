package com.kursx.smartbook.parallator;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.parallator.databinding.ItemParallatorBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001'By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ChapterItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "removeListener", "Lkotlin/Function2;", "", "createFileListener", "createTextListener", "editListener", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/parallator/ParallatorViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/parallator/ChapterItem;", "item", "deletable", "v", "(Lcom/kursx/smartbook/parallator/ChapterItem;Z)V", "s", "l", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "m", "Lkotlin/jvm/functions/Function1;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function2;", "o", TtmlNode.TAG_P, "Lcom/kursx/smartbook/parallator/databinding/ItemParallatorBinding;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/parallator/databinding/ItemParallatorBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/kursx/smartbook/parallator/ChapterItemHolder$Mode;", "r", "Lcom/kursx/smartbook/parallator/ChapterItemHolder$Mode;", C14170v8.a.f104004s, "Mode", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterItemHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ParallatorViewModel viewModel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 removeListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function2 createFileListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function2 createTextListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Function2 editListener;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ItemParallatorBinding view;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Mode mode;

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ChapterItemHolder$Mode;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Mode {
        Initial,
        Default,
        Menu,
        Translation;


        /* JADX INFO: renamed from: h */
        private static final /* synthetic */ EnumEntries f112276h = EnumEntriesKt.m151454a(m104733a());
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f112277a;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.Default.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.Menu.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Mode.Translation.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f112277a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterItemHolder(ParallatorViewModel viewModel, Function1 removeListener, Function2 createFileListener, Function2 createTextListener, Function2 editListener, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f112418c, parent, false));
        Intrinsics.m151744j(viewModel, "viewModel");
        Intrinsics.m151744j(removeListener, "removeListener");
        Intrinsics.m151744j(createFileListener, "createFileListener");
        Intrinsics.m151744j(createTextListener, "createTextListener");
        Intrinsics.m151744j(editListener, "editListener");
        Intrinsics.m151744j(parent, "parent");
        this.viewModel = viewModel;
        this.removeListener = removeListener;
        this.createFileListener = createFileListener;
        this.createTextListener = createTextListener;
        this.editListener = editListener;
        ItemParallatorBinding itemParallatorBindingM104853a = ItemParallatorBinding.m104853a(this.itemView);
        Intrinsics.m151743i(itemParallatorBindingM104853a, "bind(...)");
        this.view = itemParallatorBindingM104853a;
        this.mode = Mode.Initial;
        EditText chapter = itemParallatorBindingM104853a.f112454b;
        Intrinsics.m151743i(chapter, "chapter");
        chapter.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.ChapterItemHolder$special$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Integer numM108801v = ViewExtensionsKt.m108801v(this.f112278b);
                if (numM108801v != null) {
                    ((ChapterItem) this.f112278b.viewModel.mo104687q().getItems().get(numM108801v.intValue())).m104709l(String.valueOf(s2));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        itemParallatorBindingM104853a.f112458f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104723m(this.f112426b, view);
            }
        });
        itemParallatorBindingM104853a.f112459g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104724n(this.f112427b, view);
            }
        });
        itemParallatorBindingM104853a.f112455c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104725o(this.f112462b, view);
            }
        });
        itemParallatorBindingM104853a.f112460h.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104726p(this.f112463b, view);
            }
        });
        itemParallatorBindingM104853a.f112456d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104727q(this.f112464b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m104723m(ChapterItemHolder chapterItemHolder, View view) {
        Function2 function2 = chapterItemHolder.editListener;
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterItemHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m104724n(ChapterItemHolder chapterItemHolder, View view) {
        Function2 function2 = chapterItemHolder.editListener;
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterItemHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m104725o(ChapterItemHolder chapterItemHolder, View view) {
        Function1 function1 = chapterItemHolder.removeListener;
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterItemHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m104726p(ChapterItemHolder chapterItemHolder, View view) {
        Function2 function2 = chapterItemHolder.createTextListener;
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterItemHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Boolean.valueOf(chapterItemHolder.mode == Mode.Initial));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m104727q(ChapterItemHolder chapterItemHolder, View view) {
        Function2 function2 = chapterItemHolder.createFileListener;
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterItemHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Boolean.valueOf(chapterItemHolder.mode == Mode.Initial));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m104729t(ChapterItemHolder chapterItemHolder, ChapterItem chapterItem, boolean z2, View view) {
        Mode mode = chapterItemHolder.mode;
        Mode mode2 = Mode.Menu;
        if (mode == mode2) {
            mode2 = chapterItem.m104706i() ? Mode.Default : Mode.Initial;
        } else if (mode == Mode.Translation) {
            mode2 = Mode.Default;
        }
        chapterItemHolder.mode = mode2;
        chapterItemHolder.m104731v(chapterItem, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m104730u(ChapterItemHolder chapterItemHolder, ChapterItem chapterItem, boolean z2, View view) {
        chapterItemHolder.mode = Mode.Translation;
        chapterItemHolder.m104731v(chapterItem, z2);
    }

    /* JADX INFO: renamed from: v */
    private final void m104731v(ChapterItem item, boolean deletable) {
        ImageView menu = this.view.f112457e;
        Intrinsics.m151743i(menu, "menu");
        ViewExtensionsKt.m108795p(menu);
        Button text = this.view.f112460h;
        Intrinsics.m151743i(text, "text");
        ViewExtensionsKt.m108795p(text);
        Button file = this.view.f112456d;
        Intrinsics.m151743i(file, "file");
        ViewExtensionsKt.m108795p(file);
        ImageView source = this.view.f112458f;
        Intrinsics.m151743i(source, "source");
        ViewExtensionsKt.m108795p(source);
        ImageView target = this.view.f112459g;
        Intrinsics.m151743i(target, "target");
        ViewExtensionsKt.m108795p(target);
        Button delete = this.view.f112455c;
        Intrinsics.m151743i(delete, "delete");
        ViewExtensionsKt.m108795p(delete);
        EditText chapter = this.view.f112454b;
        Intrinsics.m151743i(chapter, "chapter");
        ViewExtensionsKt.m108795p(chapter);
        Button translation = this.view.f112461i;
        Intrinsics.m151743i(translation, "translation");
        ViewExtensionsKt.m108795p(translation);
        this.view.f112457e.setImageResource(R.drawable.f112385a);
        int i3 = WhenMappings.f112277a[this.mode.ordinal()];
        if (i3 == 1) {
            ImageView menu2 = this.view.f112457e;
            Intrinsics.m151743i(menu2, "menu");
            ViewExtensionsKt.m108797r(menu2);
            Button text2 = this.view.f112460h;
            Intrinsics.m151743i(text2, "text");
            ViewExtensionsKt.m108797r(text2);
            Button file2 = this.view.f112456d;
            Intrinsics.m151743i(file2, "file");
            ViewExtensionsKt.m108797r(file2);
            return;
        }
        if (i3 == 2) {
            Button delete2 = this.view.f112455c;
            Intrinsics.m151743i(delete2, "delete");
            ViewExtensionsKt.m108795p(delete2);
            EditText chapter2 = this.view.f112454b;
            Intrinsics.m151743i(chapter2, "chapter");
            ViewExtensionsKt.m108797r(chapter2);
            Button translation2 = this.view.f112461i;
            Intrinsics.m151743i(translation2, "translation");
            ViewExtensionsKt.m108795p(translation2);
            if (item.m104706i()) {
                ImageView source2 = this.view.f112458f;
                Intrinsics.m151743i(source2, "source");
                ViewExtensionsKt.m108797r(source2);
            }
            if (item.m104707j()) {
                ImageView target2 = this.view.f112459g;
                Intrinsics.m151743i(target2, "target");
                ViewExtensionsKt.m108797r(target2);
            }
            if (item.getNew() || !item.m104707j() || deletable) {
                ImageView menu3 = this.view.f112457e;
                Intrinsics.m151743i(menu3, "menu");
                ViewExtensionsKt.m108797r(menu3);
                return;
            } else {
                ImageView menu4 = this.view.f112457e;
                Intrinsics.m151743i(menu4, "menu");
                ViewExtensionsKt.m108795p(menu4);
                return;
            }
        }
        if (i3 != 3) {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            Button file3 = this.view.f112456d;
            Intrinsics.m151743i(file3, "file");
            ViewExtensionsKt.m108797r(file3);
            Button text3 = this.view.f112460h;
            Intrinsics.m151743i(text3, "text");
            ViewExtensionsKt.m108797r(text3);
            ImageView menu5 = this.view.f112457e;
            Intrinsics.m151743i(menu5, "menu");
            ViewExtensionsKt.m108797r(menu5);
            this.view.f112457e.setImageResource(R.drawable.f112386b);
            return;
        }
        if (item.m104706i() && !item.m104707j()) {
            Button translation3 = this.view.f112461i;
            Intrinsics.m151743i(translation3, "translation");
            ViewExtensionsKt.m108797r(translation3);
        }
        ImageView menu6 = this.view.f112457e;
        Intrinsics.m151743i(menu6, "menu");
        ViewExtensionsKt.m108797r(menu6);
        Button delete3 = this.view.f112455c;
        Intrinsics.m151743i(delete3, "delete");
        ViewExtensionsKt.m108797r(delete3);
        this.view.f112457e.setImageResource(R.drawable.f112386b);
        if (!(this.viewModel instanceof BookUpdatingViewModel) || deletable) {
            Button delete4 = this.view.f112455c;
            Intrinsics.m151743i(delete4, "delete");
            ViewExtensionsKt.m108797r(delete4);
        } else {
            Button delete5 = this.view.f112455c;
            Intrinsics.m151743i(delete5, "delete");
            ViewExtensionsKt.m108795p(delete5);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m104732s(final ChapterItem item, final boolean deletable) {
        Intrinsics.m151744j(item, "item");
        this.view.f112454b.setEnabled(true);
        this.mode = !item.m104706i() ? Mode.Initial : Mode.Default;
        m104731v(item, deletable);
        this.view.f112457e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104729t(this.f112419b, item, deletable, view);
            }
        });
        this.view.f112461i.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterItemHolder.m104730u(this.f112423b, item, deletable, view);
            }
        });
        if (item.m104703f() != null) {
            this.view.f112458f.setImageResource(com.kursx.smartbook.res.R.drawable.f114238S);
        } else {
            String source = item.getSource();
            if (source != null && source.length() != 0) {
                this.view.f112458f.setImageResource(com.kursx.smartbook.res.R.drawable.f114228I);
            }
        }
        if (item.m104705h() != null) {
            this.view.f112459g.setImageResource(com.kursx.smartbook.res.R.drawable.f114238S);
        } else {
            String translation = item.getTranslation();
            if (translation != null && translation.length() != 0) {
                this.view.f112459g.setImageResource(com.kursx.smartbook.res.R.drawable.f114228I);
            }
        }
        this.view.f112454b.setText(item.getName());
        if (!item.getDeleted()) {
            this.view.f112458f.setEnabled(true);
            return;
        }
        ImageView source2 = this.view.f112458f;
        Intrinsics.m151743i(source2, "source");
        ViewExtensionsKt.m108797r(source2);
        this.view.f112458f.setImageResource(com.kursx.smartbook.res.R.drawable.f114250j);
        ImageView target = this.view.f112459g;
        Intrinsics.m151743i(target, "target");
        ViewExtensionsKt.m108795p(target);
        ImageView menu = this.view.f112457e;
        Intrinsics.m151743i(menu, "menu");
        ViewExtensionsKt.m108795p(menu);
        this.view.f112454b.setEnabled(false);
        this.view.f112458f.setEnabled(false);
    }
}
