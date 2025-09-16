import React, { useEffect, useState } from 'react';

function StatisticsPanel() {
    const [stats, setStats] = useState({ totalPoints: 0, missedPoints: 0, area: 0 });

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
            <h3>Статистика</h3>
            <ul>
                <li>Всего точек: {stats.totalPoints}</li>
                <li>Точек вне области: {stats.missedPoints}</li>
                <li>Площадь фигуры: {stats.area.toFixed(2)}</li>
            </ul>
        </div>
    );
}

export default StatisticsPanel;
