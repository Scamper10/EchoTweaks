# How much combining
BONUS_FACTOR = 0.5


def combine_points_with_bonus(scoreA:int, scoreB:int) -> int:
    """
    Combines two scores, and adds a bonus based on
    how different they are
    and BONUS_FACTOR
    """
    minScore = min(scoreA, scoreB)
    maxScore = max(scoreA, scoreB)

    total  = maxScore + minScore
    difference = maxScore - minScore

    bonusScaleFactor = 1 - difference / total

    return int(maxScore + 0.5*minScore*bonusScaleFactor)