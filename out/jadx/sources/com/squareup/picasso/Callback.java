package com.squareup.picasso;

/* JADX INFO: loaded from: classes6.dex */
public interface Callback {

    /* JADX INFO: loaded from: classes11.dex */
    public static class EmptyCallback implements Callback {
        @Override // com.squareup.picasso.Callback
        /* JADX INFO: renamed from: a */
        public void mo119543a(Exception exc) {
        }

        @Override // com.squareup.picasso.Callback
        public void onSuccess() {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo119543a(Exception exc);

    void onSuccess();
}
