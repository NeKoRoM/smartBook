package com.kursx.smartbook.chapters.statistics.word;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.chapters.R;
import com.kursx.smartbook.chapters.databinding.ItemWordCountBinding;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "wordCardManagerButtonController", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "ngslTagListener", "<init>", "(Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/chapters/statistics/word/WordItem;", "item", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "j", "(Lcom/kursx/smartbook/chapters/statistics/word/WordItem;Lkotlinx/coroutines/CoroutineScope;)V", "l", "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "Lcom/kursx/smartbook/chapters/databinding/ItemWordCountBinding;", "m", "Lcom/kursx/smartbook/chapters/databinding/ItemWordCountBinding;", "binding", "Lkotlinx/coroutines/Job;", C13832nb.f102296q, "Lkotlinx/coroutines/Job;", "addButtonJob", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordStatisticsHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final WordCardManagerButtonControllerImpl wordCardManagerButtonController;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemWordCountBinding binding;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Job addButtonJob;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordStatisticsHolder(WordCardManagerButtonControllerImpl wordCardManagerButtonController, ViewGroup parent, final Function1 ngslTagListener) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f106790g, parent, false));
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(ngslTagListener, "ngslTagListener");
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        ItemWordCountBinding itemWordCountBindingM100873a = ItemWordCountBinding.m100873a(this.itemView);
        Intrinsics.m151743i(itemWordCountBindingM100873a, "bind(...)");
        this.binding = itemWordCountBindingM100873a;
        itemWordCountBindingM100873a.f106855d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.word.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordStatisticsHolder.m101005g(ngslTagListener, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m101005g(Function1 function1, WordStatisticsHolder wordStatisticsHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(wordStatisticsHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m101008j(WordItem item, CoroutineScope coroutineScope) {
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Job job = this.addButtonJob;
        String str = null;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.addButtonJob = BuildersKt__Builders_commonKt.m158294d(coroutineScope, Dispatchers.m158455c(), null, new WordStatisticsHolder$bind$1(this, item, null), 2, null);
        this.binding.f106857f.setText(StringExtensionsKt.m108767f(item.getWord()));
        if (item.getKnown()) {
            this.binding.f106857f.setCompoundDrawablePadding(DisplayManager.f117298a.m108240b(4));
            this.binding.f106857f.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.kursx.smartbook.res.R.drawable.f114257q, 0);
        } else {
            this.binding.f106857f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.binding.f106854c.setText(String.valueOf(item.getFrequency()));
        WordTop wordTopPosition = item.getWordTopPosition();
        if (KotlinExtensionsKt.m108753h(wordTopPosition != null ? Integer.valueOf(wordTopPosition.getTop()) : null) == 0) {
            TextView ngslTag = this.binding.f106855d;
            Intrinsics.m151743i(ngslTag, "ngslTag");
            ViewExtensionsKt.m108795p(ngslTag);
            return;
        }
        TextView ngslTag2 = this.binding.f106855d;
        Intrinsics.m151743i(ngslTag2, "ngslTag");
        ViewExtensionsKt.m108797r(ngslTag2);
        TextView textView = this.binding.f106855d;
        WordTop wordTopPosition2 = item.getWordTopPosition();
        if (wordTopPosition2 != null) {
            str = wordTopPosition2.getTag() + " " + wordTopPosition2.getTop();
        }
        textView.setText(str);
    }
}
