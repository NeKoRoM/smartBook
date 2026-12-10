package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.dictionary.DictionaryMvpView;
import com.kursx.smartbook.dictionary.WordViewHolder;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "Lcom/kursx/smartbook/dictionary/adapters/CursorRecyclerViewAdapter;", "Lcom/kursx/smartbook/dictionary/WordViewHolder;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "presenter", "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;)V", "", "getItemCount", "()I", C14170v8.h.f104147L, "", "getItemId", "(I)J", "adapterPos", "Lcom/kursx/smartbook/shared/dto/WordCard;", TtmlNode.TAG_P, "(I)Lcom/kursx/smartbook/shared/dto/WordCard;", "", "m", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemViewType", "(I)I", "holder", "Landroid/database/Cursor;", "cursor", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/dictionary/WordViewHolder;Landroid/database/Cursor;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "r", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/dictionary/WordViewHolder;", C13832nb.f102296q, "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "o", "()Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class WordCardsAdapter extends CursorRecyclerViewAdapter<WordViewHolder> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DictionaryMvpPresenter presenter;

    public WordCardsAdapter(DictionaryMvpPresenter presenter) {
        Intrinsics.m151744j(presenter, "presenter");
        this.presenter = presenter;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Object m102302n(WordCardsAdapter wordCardsAdapter, int i3, Continuation continuation) {
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursorM102286i = m102286i();
        if (cursorM102286i != null) {
            return cursorM102286i.getCount();
        }
        return 0;
    }

    @Override // com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        m102286i().moveToPosition(position);
        WordCard wordCardMo102281p = mo102281p(m102286i().getPosition());
        if (wordCardMo102281p == null) {
            return 0;
        }
        return (wordCardMo102281p.getPartOfSpeechIndex() == 0 || wordCardMo102281p.getText().length() > 15) ? 1 : 0;
    }

    /* JADX INFO: renamed from: m */
    public Object mo102290m(int i3, Continuation continuation) {
        return m102302n(this, i3, continuation);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final DictionaryMvpPresenter getPresenter() {
        return this.presenter;
    }

    /* JADX INFO: renamed from: p */
    public abstract WordCard mo102281p(int adapterPos);

    @Override // com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo102280j(WordViewHolder holder, Cursor cursor) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(cursor, "cursor");
        int i3 = cursor.getPosition() % 2 == 0 ? R.color.f114204p : R.color.f114190b;
        View view = holder.itemView;
        view.setBackgroundColor(ResourcesCompat.m27011d(view.getResources(), i3, holder.itemView.getContext().getTheme()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public WordViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return viewType == 0 ? new WordViewHolder((DictionaryMvpView) this.presenter.mo108887s(), parent, com.kursx.smartbook.dictionary.R.layout.f108685h) : new WordViewHolder((DictionaryMvpView) this.presenter.mo108887s(), parent, com.kursx.smartbook.dictionary.R.layout.f108684g);
    }
}
