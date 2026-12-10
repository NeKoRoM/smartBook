package com.kursx.smartbook.settings.reader;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.item.ParagraphItem;
import com.kursx.smartbook.server.Server;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/SettingsReaderAdapter;", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "Lcom/kursx/smartbook/reader/item/ParagraphItem;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/settings/reader/ReaderUIStateStub;", "model", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/settings/reader/ReaderUIStateStub;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(I)Lcom/kursx/smartbook/reader/item/ParagraphItem;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SettingsReaderAdapter extends ReaderAdapter<ParagraphItem> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsReaderAdapter(CoroutineScope coroutineScope, ReaderUIStateStub model, Server server, ParagraphConfigurator paragraphConfigurator, Function1 sendEvent, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool) {
        super(sendEvent, model.m105677v(), model, model.m105679x(), model.getPrefs(), model.getFilesManager(), paragraphConfigurator, null, coroutineScope, model.getBookmarksDao(), server, recommendationsRepository, wordsRepository, speakingController, recycledViewPool);
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public ParagraphItem getItem(int position) {
        return (ParagraphItem) getChapterTextProvider().mo105813d(position);
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 9;
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.m151744j(viewHolder, "viewHolder");
        ParagraphHolder paragraphHolder = (ParagraphHolder) viewHolder;
        paragraphHolder.m105516R(position, getItem(position));
        if (position == 1) {
            paragraphHolder.getTranslate().performClick();
        }
    }

    @Override // com.kursx.smartbook.reader.adapter.ReaderAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new ParagraphHolder(parent, (ReaderAdapter) this, getReaderUIState(), getPrefs(), getSpeakingController(), getChapterTextProvider(), getChapterTranslationProvider(), getWordsRepository(), new ParagraphsCommonData(getPrefs(), getReaderUIState().getChapterModel(), getReaderUIState().getSettings(), getChapterTranslationProvider()), getParagraphConfigurator());
    }
}
