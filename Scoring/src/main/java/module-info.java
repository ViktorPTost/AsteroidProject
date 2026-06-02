import dk.sdu.viktor.cbse.common.scoring.ScoringSPI;

module Scoring {
    requires Common;
    requires CommonScoring;
    requires spring.web;
    provides ScoringSPI with dk.sdu.viktor.cbse.scoringclient.ScoringClient;
}
