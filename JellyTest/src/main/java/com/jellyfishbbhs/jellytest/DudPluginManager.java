package com.jellyfishbbhs.jellytest;

import java.util.HashMap;

//there is DEFINITELY a better way to do this
//this code is going to be a plugin manager that does nothing so RunTests is compatible with those who use panels and those who don't
public class DudPluginManager implements JellyTestPluginManager{
    @Override
    public HashMap<Integer, Boolean> getServerUpdates() {return new HashMap<>();}
    @Override
    public void updateClient(TestSet set, TestResults results, boolean isNewTestSet) {}
}
