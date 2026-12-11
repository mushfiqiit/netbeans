/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.netbeans.libs.jstestdriver.api;

import org.netbeans.api.annotations.common.CheckForNull;

import org.netbeans.api.annotations.common.NullAllowed;

/**
 *
 */
public interface TestListener {

    void onTestComplete(TestResult testResult);

    void onTestingFinished();
    
    public static class TestResult {

        public enum Result {

            passed, failed, error, started
        }
        @NullAllowed private String result;
        @NullAllowed private String message;
        @NullAllowed private String stack;
        @NullAllowed private String log;
        @NullAllowed private String testCaseName;
        @NullAllowed private String testName;
        private long time;
        private BrowserInfo browserInfo;

        public TestResult(BrowserInfo browser, @NullAllowed String result, @NullAllowed String message, @NullAllowed String log,
                          @NullAllowed String testCaseName, @NullAllowed String testName, long time, @NullAllowed String stack) {
            this.browserInfo = browser;
            this.result = result;
            this.message = message;
            this.log = log;
            this.testCaseName = testCaseName;
            this.testName = testName;
            this.time = time;
            this.stack = stack;
        }

        public Result getResult() {
            return Result.valueOf(result);
        }

        public String getMessage() {
            return message;
        }

        public String getStack() {
            return stack;
        }

        public String getLog() {
            return log;
        }

        @CheckForNull
        public String getTestCaseName() {
            return testCaseName;
        }

        @CheckForNull
        public String getTestName() {
            return testName;
        }

        public long getDuration() {
            return time;
        }

        public BrowserInfo getBrowserInfo() {
            return browserInfo;
        }
        
    }
}
