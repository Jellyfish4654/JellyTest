package com.jellyfishbbhs.jellytest;

import java.util.HashMap;

public interface JellyTestPluginManager {
    public HashMap<Integer,Boolean> getServerUpdates();
    public void updateClient(TestSet set, TestResults results, boolean isNewTestSet);
}
