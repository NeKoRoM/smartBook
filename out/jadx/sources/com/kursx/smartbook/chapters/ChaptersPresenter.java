package com.kursx.smartbook.chapters;

import com.json.C14170v8;
import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.chapters.ChaptersMvpView;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChaptersPresenter;", "Lcom/kursx/chapters/ChaptersMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/chapters/ChaptersMvpPresenter;", "<init>", "()V", "", C14170v8.h.f104147L, "", "a", "(I)V", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChaptersPresenter<V extends ChaptersMvpView> extends BasePresenter<V> implements ChaptersMvpPresenter<V> {
    @Override // com.kursx.chapters.ChaptersMvpPresenter
    /* JADX INFO: renamed from: a */
    public void mo99275a(int position) {
        ((ChaptersMvpView) mo108887s()).mo99276a(position);
    }
}
