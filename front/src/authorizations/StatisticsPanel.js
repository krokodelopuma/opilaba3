import React, { useEffect, useState } from 'react';

function StatisticsPanel() {
    const [stats, setStats] = useState({ totalPoints: 0, missedPoints: 0, accuracy: 0 });

    useEffect(() => {
        const fetchStats = () => {
            fetch('http://localhost:8080/web4_EE/rest-server/monitor/statistics', {
                credentials: 'include'
            }).then((res) => res.json())
                .then((data) => setStats(data))
                .catch((err) => console.error('Ошибка загрузки статистики:', err));
        };

        fetchStats();
        const interval = setInterval(fetchStats, 1000);

        return () => clearInterval(interval);
    }, []);

    return (
        <div>
            <ul>
                <h5>Всего точек: {stats.totalPoints}</h5>
                <h5>Точек в области: {stats.missedPoints}</h5>
                <h5>Процентное отношение промахов к попаданиям: {stats.accuracy} %</h5>
            </ul>
        </div>
    );
}

export default StatisticsPanel;
